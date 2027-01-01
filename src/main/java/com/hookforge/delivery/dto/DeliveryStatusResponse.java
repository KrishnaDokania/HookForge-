package com.hookforge.delivery.dto;

import com.hookforge.delivery.DeliveryStatus;
import java.time.LocalDateTime;

public class DeliveryStatusResponse {

    private Long id;
    private Long eventId;
    private Long endpointId;
    private DeliveryStatus status;
    private int attempts;
    private Integer responseCode;
    private String errorMessage;
    private LocalDateTime lastAttemptAt;


	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getEventId() {
		return this.eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public Long getEndpointId() {
		return this.endpointId;
	}

	public void setEndpointId(Long endpointId) {
		this.endpointId = endpointId;
	}

	public DeliveryStatus getStatus() {
		return this.status;
	}

	public void setStatus(DeliveryStatus status) {
		this.status = status;
	}

	public int getAttempts() {
		return this.attempts;
	}

	public void setAttempts(int attempts) {
		this.attempts = attempts;
	}

	public Integer getResponseCode() {
		return this.responseCode;
	}

	public void setResponseCode(Integer responseCode) {
		this.responseCode = responseCode;
	}

	public String getErrorMessage() {
		return this.errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public LocalDateTime getLastAttemptAt() {
		return this.lastAttemptAt;
	}

	public void setLastAttemptAt(LocalDateTime lastAttemptAt) {
		this.lastAttemptAt = lastAttemptAt;
	}

    // Getters and Setters
}