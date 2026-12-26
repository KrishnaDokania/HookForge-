package com.hookforge.subscription.repository;

import com.hookforge.subscription.WebhookSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WebhookSubscriptionRepository
        extends JpaRepository<WebhookSubscription, Long> {

    List<WebhookSubscription> findByEventTypeAndEndpoint_ActiveTrue(
            String eventType
    );

    Optional<WebhookSubscription> findByEndpoint_IdAndEventType(
            Long endpointId,
            String eventType
    );

    boolean existsByEndpoint_IdAndEventType(
            Long endpointId,
            String eventType
    );

    List<WebhookSubscription> findByEndpoint_Id(Long endpointId);
}