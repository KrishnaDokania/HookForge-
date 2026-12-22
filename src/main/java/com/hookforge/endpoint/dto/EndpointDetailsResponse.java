
package com.hookforge.endpoint.dto;

public class EndpointDetailsResponse {

    private Long id;
    private String url;
    private boolean active;

    public EndpointDetailsResponse(Long id, String url, boolean active) {
        this.id = id;
        this.url = url;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public boolean isActive() {
        return active;
    }
}