package com.hookforge.delivery.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hookforge.delivery.DeliveryStatus;
import com.hookforge.delivery.WebhookDelivery;
import com.hookforge.delivery.repository.WebhookDeliveryRepository;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.HexFormat;
import java.util.List;

@Component
public class WebhookDeliveryWorker {

    private final WebhookDeliveryRepository deliveryRepository;
    private final ObjectMapper objectMapper;
    private final RestClient restClient;

    public WebhookDeliveryWorker(
            WebhookDeliveryRepository deliveryRepository,
            ObjectMapper objectMapper) {

        this.deliveryRepository = deliveryRepository;
        this.objectMapper = objectMapper;
        this.restClient = RestClient.builder().build();
    }

  @Scheduled(fixedDelay = 5000)
public void processPendingDeliveries() {

    // Recover deliveries stuck in PROCESSING for 5 minutes
    List<WebhookDelivery> stuckDeliveries =
            deliveryRepository.findStuckDeliveries(
                    DeliveryStatus.PROCESSING,
                    LocalDateTime.now().minusMinutes(5)
            );

    for (WebhookDelivery delivery : stuckDeliveries) {

    if (delivery.getAttempts() >= 5) {
        delivery.setStatus(DeliveryStatus.FAILED);
        delivery.setNextRetryAt(null);
    } else {
        delivery.setStatus(DeliveryStatus.PENDING);
        delivery.setNextRetryAt(LocalDateTime.now());
    }

    deliveryRepository.save(delivery);
}

    // Process eligible pending deliveries
    List<WebhookDelivery> deliveries =
            deliveryRepository.findEligibleDeliveries(
                    DeliveryStatus.PENDING,
                    LocalDateTime.now()
            );

    for (WebhookDelivery delivery : deliveries) {
        deliver(delivery);
    }
}
 private void deliver(WebhookDelivery delivery) {

    try {
        delivery.setStatus(DeliveryStatus.PROCESSING);
        delivery.setAttempts(delivery.getAttempts() + 1);
        delivery.setLastAttemptAt(LocalDateTime.now());

        deliveryRepository.save(delivery);

        String payload = objectMapper.writeValueAsString(
                delivery.getEvent().getPayload()
        );

        String signature = generateSignature(
                payload,
                delivery.getEndpoint().getSecret()
        );

        var response = restClient.post()
                .uri(delivery.getEndpoint().getUrl())
                .header("Content-Type", "application/json")
                .header("X-HookForge-Event",
                        delivery.getEvent().getEventType())
                .header("X-HookForge-Delivery",
                        delivery.getId().toString())
                .header("X-HookForge-Signature", signature)
                .body(payload)
                .exchange((request, clientResponse) -> {

                    int statusCode =
                            clientResponse.getStatusCode().value();

                    String responseBody = new String(
                            clientResponse.getBody().readAllBytes(),
                            StandardCharsets.UTF_8
                    );

                    return new Object[]{statusCode, responseBody};
                });

        int statusCode = (int) response[0];
        String responseBody = (String) response[1];

        delivery.setResponseCode(statusCode);
        delivery.setResponseBody(responseBody);

        if (statusCode >= 200 && statusCode < 300) {

            delivery.setStatus(DeliveryStatus.SUCCESS);
            delivery.setErrorMessage(null);
            delivery.setNextRetryAt(null);

        } else {

            delivery.setErrorMessage(
                    "HTTP Error: " + statusCode
            );

            scheduleRetry(delivery);
        }

    } catch (Exception e) {

        delivery.setErrorMessage(e.getMessage());
        scheduleRetry(delivery);
    }

    deliveryRepository.save(delivery);
}

private void scheduleRetry(WebhookDelivery delivery) {

    int attempts = delivery.getAttempts();

    int[] retryDelays = {10, 30, 60, 300};

    if (attempts >= 5) {
        delivery.setStatus(DeliveryStatus.FAILED);
        delivery.setNextRetryAt(null);
        return;
    }

    if (attempts < 1) {
        delivery.setStatus(DeliveryStatus.FAILED);
        delivery.setNextRetryAt(null);
        return;
    }

    int delay = retryDelays[attempts - 1];

    delivery.setStatus(DeliveryStatus.PENDING);
    delivery.setNextRetryAt(
            LocalDateTime.now().plusSeconds(delay)
    );
}

    private String generateSignature(String payload, String secret)
            throws Exception {

        Mac mac = Mac.getInstance("HmacSHA256");

        SecretKeySpec secretKey = new SecretKeySpec(
                secret.getBytes(StandardCharsets.UTF_8),
                "HmacSHA256"
        );

        mac.init(secretKey);

        byte[] hash = mac.doFinal(
                payload.getBytes(StandardCharsets.UTF_8)
        );

        return "sha256=" + HexFormat.of().formatHex(hash);
    }
}