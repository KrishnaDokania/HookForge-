package com.hookforge.delivery.service;

import com.hookforge.delivery.DeliveryStatus;
import com.hookforge.delivery.WebhookDelivery;
import com.hookforge.delivery.repository.WebhookDeliveryRepository;
import com.hookforge.event.WebhookEvent;
import com.hookforge.endpoint.WebhookEndpoint;
import com.hookforge.subscription.service.WebhookSubscriptionService;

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
}