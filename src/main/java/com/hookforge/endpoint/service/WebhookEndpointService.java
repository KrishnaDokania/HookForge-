
package com.hookforge.endpoint.service;

import com.hookforge.endpoint.WebhookEndpoint;
import com.hookforge.endpoint.repository.WebhookEndpointRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
public class WebhookEndpointService {

    private final WebhookEndpointRepository repository;

    public WebhookEndpointService(WebhookEndpointRepository repository) {
        this.repository = repository;
    }

    public WebhookEndpoint registerEndpoint(String url) {

        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("Webhook URL cannot be empty");
        }

        WebhookEndpoint endpoint = new WebhookEndpoint();

        endpoint.setUrl(url);
        endpoint.setSecret(generateSecret());

        return repository.save(endpoint);
    }

    private String generateSecret() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }
    public List<WebhookEndpoint> getAllEndpoints() {
    return repository.findAll();
}
public Optional<WebhookEndpoint> getEndpointById(Long id) {
    return repository.findById(id);
}
public void deactivateEndpoint(Long id) {

    WebhookEndpoint endpoint = repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Endpoint not found"));

    endpoint.setActive(false);

    repository.save(endpoint);
}
public void activateEndpoint(Long id) {

    WebhookEndpoint endpoint = repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Endpoint not found"));

    endpoint.setActive(true);

    repository.save(endpoint);
}
}
