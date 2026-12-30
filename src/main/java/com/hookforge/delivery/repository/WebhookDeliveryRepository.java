package com.hookforge.delivery.repository;

import com.hookforge.delivery.WebhookDelivery;
import com.hookforge.delivery.DeliveryStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WebhookDeliveryRepository
        extends JpaRepository<WebhookDelivery, Long> {

    List<WebhookDelivery> findByEventId(Long eventId);

    List<WebhookDelivery> findByEndpointId(Long endpointId);

    List<WebhookDelivery> findByStatus(DeliveryStatus status);

    @Query("""
        SELECT d
        FROM WebhookDelivery d
        JOIN FETCH d.event
        JOIN FETCH d.endpoint
        WHERE d.status = :status
        AND (
            d.nextRetryAt IS NULL
            OR d.nextRetryAt <= :currentTime
        )
    """)
    List<WebhookDelivery> findEligibleDeliveries(
            @Param("status") DeliveryStatus status,
            @Param("currentTime") LocalDateTime currentTime
    );
    @Query("""
    SELECT d
    FROM WebhookDelivery d
    WHERE d.status = :status
    AND d.lastAttemptAt < :cutoffTime
""")
List<WebhookDelivery> findStuckDeliveries(
        @Param("status") DeliveryStatus status,
        @Param("cutoffTime") LocalDateTime cutoffTime
);
}