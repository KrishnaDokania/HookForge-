package com.hookforge.subscription.service;

import com.hookforge.endpoint.WebhookEndpoint;
import com.hookforge.endpoint.service.WebhookEndpointService;
import com.hookforge.subscription.WebhookSubscription;
import com.hookforge.subscription.repository.WebhookSubscriptionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WebhookSubscriptionService {

    private final WebhookSubscriptionRepository subscriptionRepository;
    private final WebhookEndpointService endpointService;

    public WebhookSubscriptionService(
            WebhookSubscriptionRepository subscriptionRepository,
            WebhookEndpointService endpointService) {

        this.subscriptionRepository = subscriptionRepository;
        this.endpointService = endpointService;
    }

    @Transactional
    public WebhookSubscription subscribe(Long endpointId, String eventType) {

        if (eventType == null || eventType.isBlank()) {
            throw new IllegalArgumentException("Event type is required");
        }

        WebhookEndpoint endpoint = endpointService.getEndpointById(endpointId)
                .orElseThrow(() -> new RuntimeException("Endpoint not found"));

        if (subscriptionRepository.existsByEndpoint_IdAndEventType(
                endpointId, eventType)) {
            throw new IllegalArgumentException(
                    "Endpoint is already subscribed to this event type");
        }

        WebhookSubscription subscription = new WebhookSubscription();
        subscription.setEndpoint(endpoint);
        subscription.setEventType(eventType);

        return subscriptionRepository.save(subscription);
    }

    public List<WebhookEndpoint> getActiveEndpointsForEvent(String eventType) {

        return subscriptionRepository
                .findByEventTypeAndEndpoint_ActiveTrue(eventType)
                .stream()
                .map(WebhookSubscription::getEndpoint)
                .toList();
    }

    @Transactional
    public void unsubscribe(Long endpointId, String eventType) {

        WebhookSubscription subscription = subscriptionRepository
                .findByEndpoint_IdAndEventType(endpointId, eventType)
                .orElseThrow(() -> new RuntimeException(
                        "Subscription not found"));

        subscriptionRepository.delete(subscription);
    }
}