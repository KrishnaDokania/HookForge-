package com.hookforge.endpoint.repository;

import com.hookforge.endpoint.WebhookEndpoint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WebhookEndpointRepository
        extends JpaRepository<WebhookEndpoint, Long> {

}