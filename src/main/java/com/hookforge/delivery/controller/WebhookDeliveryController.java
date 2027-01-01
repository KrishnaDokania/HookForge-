package com.hookforge.delivery.controller;

import com.hookforge.delivery.dto.DeliveryStatusResponse;
import com.hookforge.delivery.service.WebhookDeliveryService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deliveries")
public class WebhookDeliveryController {

    private final WebhookDeliveryService deliveryService;

    public WebhookDeliveryController(
            WebhookDeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @GetMapping("/{deliveryId}")
    public ResponseEntity<DeliveryStatusResponse> getDeliveryStatus(
            @PathVariable Long deliveryId) {

        DeliveryStatusResponse response =
                deliveryService.getDeliveryStatus(deliveryId);

        return ResponseEntity.ok(response);
    }
}