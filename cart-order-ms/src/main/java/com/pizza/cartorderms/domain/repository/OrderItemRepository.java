package com.pizza.cartorderms.domain.repository;

import com.pizza.cartorderms.domain.model.OrderItem;
import java.util.List;

public interface OrderItemRepository {
    List<OrderItem> saveAll(Iterable<OrderItem> items);
    List<OrderItem> findByOrderId(Long orderId);
}
