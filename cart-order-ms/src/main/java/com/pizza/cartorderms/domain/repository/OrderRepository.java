package com.pizza.cartorderms.domain.repository;

import com.pizza.cartorderms.domain.model.Order;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(Long id);
}
