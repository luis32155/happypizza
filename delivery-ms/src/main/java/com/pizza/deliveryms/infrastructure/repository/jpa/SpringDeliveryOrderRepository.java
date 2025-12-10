package com.pizza.deliveryms.infrastructure.repository.jpa;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDeliveryOrderRepository extends JpaRepository<DeliveryOrderEntity, Long> {
    Optional<DeliveryOrderEntity> findByOrderId(Long orderId);
}
