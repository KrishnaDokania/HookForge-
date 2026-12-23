
package com.hookforge.event.controller;

import com.hookforge.event.WebhookEvent;
import com.hookforge.event.dto.WebhookEventRequest;
import com.hookforge.event.service.WebhookEventService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class WebhookEventController {

    private final WebhookEventService eventService;

    public WebhookEventController(WebhookEventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<WebhookEvent> createEvent(
            @RequestBody WebhookEventRequest request) {

      WebhookEvent event = eventService.createEvent(
        request.getIdempotencyKey(),
        request.getEventType(),
        request.getPayload()
);
        return ResponseEntity.status(HttpStatus.CREATED).body(event);
    }
}
