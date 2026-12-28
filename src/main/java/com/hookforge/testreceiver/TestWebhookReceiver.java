package com.hookforge.testreceiver;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/test-receiver")
public class TestWebhookReceiver {

    @PostMapping
    public ResponseEntity<String> receiveWebhook(
            @RequestBody Map<String, Object> payload,
            @RequestHeader("X-HookForge-Event") String eventType,
            @RequestHeader("X-HookForge-Delivery") String deliveryId,
            @RequestHeader("X-HookForge-Signature") String signature) {

        System.out.println("========== WEBHOOK RECEIVED ==========");
        System.out.println("Event Type: " + eventType);
        System.out.println("Delivery ID: " + deliveryId);
        System.out.println("Signature: " + signature);
        System.out.println("Payload: " + payload);
        System.out.println("======================================");

        return ResponseEntity.ok("Webhook received successfully");
    }
}