
package com.hookforge.delivery.service;

import com.hookforge.delivery.DeliveryStatus;
import com.hookforge.delivery.WebhookDelivery;
import com.hookforge.delivery.repository.WebhookDeliveryRepository;

import com.hookforge.event.WebhookEvent;
import com.hookforge.endpoint.WebhookEndpoint;
import com.hookforge.endpoint.service.WebhookEndpointService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WebhookDeliveryService {

    private final WebhookDeliveryRepository deliveryRepository;
    private final WebhookEndpointService endpointService;

    public WebhookDeliveryService(
            WebhookDeliveryRepository deliveryRepository,
            WebhookEndpointService endpointService) {

        this.deliveryRepository = deliveryRepository;
        this.endpointService = endpointService;
    }

    @Transactional
    public List<WebhookDelivery> createDeliveries(WebhookEvent event) {

        List<WebhookEndpoint> endpoints =
                endpointService.getAllActiveEndpoints();

        List<WebhookDelivery> deliveries = endpoints.stream()
                .map(endpoint -> {
                    WebhookDelivery delivery = new WebhookDelivery();

                    delivery.setEvent(event);
                    delivery.setEndpoint(endpoint);
                    delivery.setStatus(DeliveryStatus.PENDING);
                    delivery.setAttempts(0);

                    return delivery;
                })
                .toList();

        return deliveryRepository.saveAll(deliveries);
    }
}
