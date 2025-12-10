package com.pizza.cartorderms.infrastructure.repository.jpa;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringOrderItemRepository extends JpaRepository<OrderItemEntity, Long> {
    List<OrderItemEntity> findByOrderId(Long orderId);
}
