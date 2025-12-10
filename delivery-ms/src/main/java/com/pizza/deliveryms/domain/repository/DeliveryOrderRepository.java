package com.pizza.deliveryms.domain.repository;

import com.pizza.deliveryms.domain.model.DeliveryOrder;
import java.util.Optional;

public interface DeliveryOrderRepository {
    DeliveryOrder save(DeliveryOrder deliveryOrder);
    Optional<DeliveryOrder> findByOrderId(Long orderId);
}
