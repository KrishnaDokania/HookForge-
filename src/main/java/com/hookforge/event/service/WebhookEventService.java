package com.hookforge.event.service;

import com.hookforge.event.EventStatus;
import com.hookforge.event.WebhookEvent;
import com.hookforge.event.repository.WebhookEventRepository;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class WebhookEventService {

    private final WebhookEventRepository repository;

    public WebhookEventService(WebhookEventRepository repository) {
        this.repository = repository;
    }

    public WebhookEvent createEvent(
            String idempotencyKey,
            String eventType,
            Map<String, Object> payload) {

        if (repository.existsByIdempotencyKey(idempotencyKey)) {
            return repository.findByIdempotencyKey(idempotencyKey)
                    .orElseThrow();
        }

        WebhookEvent event = new WebhookEvent();

        event.setIdempotencyKey(idempotencyKey);
        event.setEventType(eventType);
        event.setPayload(payload);
        event.setStatus(EventStatus.PENDING);

        return repository.save(event);
    }
}