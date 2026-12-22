
package com.hookforge.endpoint.controller;
import java.util.List;
import com.hookforge.endpoint.dto.EndpointDetailsResponse;
import com.hookforge.endpoint.WebhookEndpoint;
import com.hookforge.endpoint.dto.EndpointRequest;
import com.hookforge.endpoint.dto.EndpointResponse;
import com.hookforge.endpoint.service.WebhookEndpointService;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/endpoints")
public class WebhookEndpointController {

    private final WebhookEndpointService service;

    public WebhookEndpointController(WebhookEndpointService service) {
        this.service = service;
    }

    @PostMapping
    public EndpointResponse registerEndpoint(
            @RequestBody EndpointRequest request) {

        WebhookEndpoint endpoint =
                service.registerEndpoint(request.getUrl());

        return new EndpointResponse(
                endpoint.getId(),
                endpoint.getUrl(),
                endpoint.getSecret(),
                endpoint.isActive()
        );
    }
    @GetMapping
public List<EndpointDetailsResponse> getAllEndpoints() {

    return service.getAllEndpoints()
            .stream()
            .map(endpoint -> new EndpointDetailsResponse(
                    endpoint.getId(),
                    endpoint.getUrl(),
                    endpoint.isActive()
            ))
            .toList();
}
@GetMapping("/{id}")
public ResponseEntity<EndpointDetailsResponse> getEndpointById(
        @PathVariable Long id) {

    WebhookEndpoint endpoint = service.getEndpointById(id)
            .orElseThrow(() ->
                    new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Endpoint not found with id: " + id
                    )
            );

    return ResponseEntity.ok(
            new EndpointDetailsResponse(
                    endpoint.getId(),
                    endpoint.getUrl(),
                    endpoint.isActive()
            )
    );
}
@DeleteMapping("/{id}")
public ResponseEntity<Void> deactivateEndpoint(
        @PathVariable Long id) {

    service.deactivateEndpoint(id);

    return ResponseEntity.noContent().build();
}
@PatchMapping("/{id}/activate")
public ResponseEntity<Void> activateEndpoint(
        @PathVariable Long id) {

    service.activateEndpoint(id);

    return ResponseEntity.noContent().build();
}

}
