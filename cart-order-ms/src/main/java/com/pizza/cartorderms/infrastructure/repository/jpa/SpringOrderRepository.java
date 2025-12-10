package com.pizza.cartorderms.infrastructure.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringOrderRepository extends JpaRepository<OrderEntity, Long> {
}
