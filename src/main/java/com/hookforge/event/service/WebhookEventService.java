
package com.hookforge.event.service;

import com.hookforge.event.EventStatus;
import com.hookforge.event.WebhookEvent;
import com.hookforge.event.repository.WebhookEventRepository;

import com.hookforge.delivery.service.WebhookDeliveryService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class WebhookEventService {

    private final WebhookEventRepository repository;
    private final WebhookDeliveryService deliveryService;

    public WebhookEventService(
            WebhookEventRepository repository,
            WebhookDeliveryService deliveryService) {

        this.repository = repository;
        this.deliveryService = deliveryService;
    }

    @Transactional
    public WebhookEvent createEvent(
            String idempotencyKey,
            String eventType,
            Map<String, Object> payload) {

        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException(
                    "Idempotency key is required");
        }

        if (eventType == null || eventType.isBlank()) {
            throw new IllegalArgumentException(
                    "Event type is required");
        }

        if (payload == null) {
            throw new IllegalArgumentException(
                    "Event payload is required");
        }

        // Check whether event already exists
        if (repository.existsByIdempotencyKey(idempotencyKey)) {

            return repository.findByIdempotencyKey(idempotencyKey)
                    .orElseThrow();
        }

        // Create new event
        WebhookEvent event = new WebhookEvent();

        event.setIdempotencyKey(idempotencyKey);
        event.setEventType(eventType);
        event.setPayload(payload);
        event.setStatus(EventStatus.PENDING);

        // Save event
        WebhookEvent savedEvent = repository.save(event);

        // Create delivery records for active endpoints
        deliveryService.createDeliveries(savedEvent);

        return savedEvent;
    }
}
