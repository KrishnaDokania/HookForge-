package com.hookforge.delivery.service;
import com.hookforge.delivery.dto.DeliveryStatusResponse;
import org.springframework.transaction.annotation.Transactional;
import com.hookforge.delivery.DeliveryStatus;
import com.hookforge.delivery.WebhookDelivery;
import com.hookforge.delivery.repository.WebhookDeliveryRepository;
import com.hookforge.event.WebhookEvent;
import com.hookforge.endpoint.WebhookEndpoint;
import com.hookforge.subscription.service.WebhookSubscriptionService;
import com.hookforge.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WebhookDeliveryService {

    private final WebhookDeliveryRepository deliveryRepository;
    private final WebhookSubscriptionService subscriptionService;

    public WebhookDeliveryService(
            WebhookDeliveryRepository deliveryRepository,
            WebhookSubscriptionService subscriptionService) {

        this.deliveryRepository = deliveryRepository;
        this.subscriptionService = subscriptionService;
    }

    @Transactional
    public List<WebhookDelivery> createDeliveries(WebhookEvent event) {

        List<WebhookEndpoint> endpoints =
                subscriptionService.getActiveEndpointsForEvent(
                        event.getEventType()
                );

        List<WebhookDelivery> deliveries = endpoints.stream()
                .map(endpoint -> {
                    WebhookDelivery delivery = new WebhookDelivery();

                    delivery.setEvent(event);
                    delivery.setEndpoint(endpoint);
                    delivery.setStatus(DeliveryStatus.PENDING);
                    delivery.setAttempts(0);

                    return delivery;
                })
                .toList();

        return deliveryRepository.saveAll(deliveries);
    }
    @Transactional(readOnly = true)
public DeliveryStatusResponse getDeliveryStatus(Long deliveryId) {

    WebhookDelivery delivery = deliveryRepository.findById(deliveryId)
           .orElseThrow(() -> new ResourceNotFoundException(
        "Delivery not found with ID: " + deliveryId
));


    DeliveryStatusResponse response = new DeliveryStatusResponse();

    response.setId(delivery.getId());
    response.setEventId(delivery.getEvent().getId());
    response.setEndpointId(delivery.getEndpoint().getId());
    response.setStatus(delivery.getStatus());
    response.setAttempts(delivery.getAttempts());
    response.setResponseCode(delivery.getResponseCode());
    response.setErrorMessage(delivery.getErrorMessage());
    response.setLastAttemptAt(delivery.getLastAttemptAt());

    return response;
}
}