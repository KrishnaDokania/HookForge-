

package com.hookforge.endpoint.dto;

public class EndpointResponse {

    private Long id;
    private String url;
    private String secret;
    private boolean active;

    public EndpointResponse(Long id, String url,
                            String secret, boolean active) {
        this.id = id;
        this.url = url;
        this.secret = secret;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public String getSecret() {
        return secret;
    }

    public boolean isActive() {
        return active;
    }
}
