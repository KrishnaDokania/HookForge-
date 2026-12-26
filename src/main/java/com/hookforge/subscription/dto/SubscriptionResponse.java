package com.hookforge.subscription.dto;

import java.time.LocalDateTime;

public class SubscriptionResponse {

    private Long id;
    private Long endpointId;
    private String eventType;
    private LocalDateTime createdAt;

    public SubscriptionResponse(
            Long id,
            Long endpointId,
            String eventType,
            LocalDateTime createdAt) {

        this.id = id;
        this.endpointId = endpointId;
        this.eventType = eventType;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getEndpointId() {
        return endpointId;
    }

    public String getEventType() {
        return eventType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}