
package com.hookforge.delivery;

import com.hookforge.event.WebhookEvent;
import com.hookforge.endpoint.WebhookEndpoint;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "webhook_deliveries",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"event_id", "endpoint_id"}
        )
    }
)
public class WebhookDelivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private WebhookEvent event;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "endpoint_id", nullable = false)
    private WebhookEndpoint endpoint;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeliveryStatus status = DeliveryStatus.PENDING;

    @Column(nullable = false)
    private int attempts = 0;

    private LocalDateTime lastAttemptAt;

    private Integer responseCode;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @Column(columnDefinition = "TEXT")
private String responseBody;

@Column(columnDefinition = "TEXT")
private String errorMessage;
@Column(name = "next_retry_at")
private LocalDateTime nextRetryAt;
public LocalDateTime getNextRetryAt() {
    return nextRetryAt;
}
public void setNextRetryAt(LocalDateTime nextRetryAt) {
    this.nextRetryAt = nextRetryAt;
}

    public WebhookDelivery() {
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public WebhookEvent getEvent() {
        return event;
    }

    public void setEvent(WebhookEvent event) {
        this.event = event;
    }

    public WebhookEndpoint getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(WebhookEndpoint endpoint) {
        this.endpoint = endpoint;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public void setStatus(DeliveryStatus status) {
        this.status = status;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public LocalDateTime getLastAttemptAt() {
        return lastAttemptAt;
    }

    public void setLastAttemptAt(LocalDateTime lastAttemptAt) {
        this.lastAttemptAt = lastAttemptAt;
    }

    public Integer getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(Integer responseCode) {
        this.responseCode = responseCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public String getResponseBody() {
    return responseBody;
}

public void setResponseBody(String responseBody) {
    this.responseBody = responseBody;
}

public String getErrorMessage() {
    return errorMessage;
}

public void setErrorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
}
    
}
