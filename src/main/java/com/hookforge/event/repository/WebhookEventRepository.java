
package com.hookforge.event.repository;

import com.hookforge.event.WebhookEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WebhookEventRepository
        extends JpaRepository<WebhookEvent, Long> {

    boolean existsByIdempotencyKey(String idempotencyKey);

    Optional<WebhookEvent> findByIdempotencyKey(String idempotencyKey);

}
