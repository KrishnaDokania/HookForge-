package com.hookforge.subscription.controller;

import com.hookforge.subscription.WebhookSubscription;
import com.hookforge.subscription.dto.SubscriptionRequest;
import com.hookforge.subscription.dto.SubscriptionResponse;
import com.hookforge.subscription.service.WebhookSubscriptionService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscriptions")
public class WebhookSubscriptionController {

    private final WebhookSubscriptionService subscriptionService;

    public WebhookSubscriptionController(
            WebhookSubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SubscriptionResponse subscribe(
            @RequestBody SubscriptionRequest request) {

        WebhookSubscription subscription =
                subscriptionService.subscribe(
                        request.getEndpointId(),
                        request.getEventType()
                );

        return new SubscriptionResponse(
                subscription.getId(),
                subscription.getEndpoint().getId(),
                subscription.getEventType(),
                subscription.getCreatedAt()
        );
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unsubscribe(
            @RequestParam Long endpointId,
            @RequestParam String eventType) {

        subscriptionService.unsubscribe(endpointId, eventType);
    }
}