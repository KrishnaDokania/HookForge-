
package com.hookforge.subscription;

import com.hookforge.endpoint.WebhookEndpoint;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "webhook_subscriptions",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"endpoint_id", "event_type"}
        )
    }
)
public class WebhookSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "endpoint_id", nullable = false)
    private WebhookEndpoint endpoint;

    @Column(name = "event_type", nullable = false)
    private String eventType;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public WebhookSubscription() {
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public WebhookEndpoint getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(WebhookEndpoint endpoint) {
        this.endpoint = endpoint;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
