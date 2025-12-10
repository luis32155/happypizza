package com.pizza.deliveryms.infrastructure.repository.jpa;

import com.pizza.deliveryms.domain.model.DeliveryOrder;
import com.pizza.deliveryms.domain.repository.DeliveryOrderRepository;
import java.time.LocalDateTime;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeliveryOrderRepositoryJpaAdapter implements DeliveryOrderRepository {

    private final SpringDeliveryOrderRepository repository;

    @Override
    public DeliveryOrder save(DeliveryOrder deliveryOrder) {
        DeliveryOrderEntity entity = toEntity(deliveryOrder);
        if (entity.getAssignedAt() == null) {
            entity.setAssignedAt(LocalDateTime.now());
        }
        return toDomain(repository.save(entity));
    }

    @Override
    public Optional<DeliveryOrder> findByOrderId(Long orderId) {
        return repository.findByOrderId(orderId).map(this::toDomain);
    }

    private DeliveryOrderEntity toEntity(DeliveryOrder deliveryOrder) {
        return DeliveryOrderEntity.builder()
                .id(deliveryOrder.getId())
                .orderId(deliveryOrder.getOrderId())
                .address(deliveryOrder.getAddress())
                .status(deliveryOrder.getStatus())
                .assignedAt(deliveryOrder.getAssignedAt())
                .build();
    }

    private DeliveryOrder toDomain(DeliveryOrderEntity entity) {
        return DeliveryOrder.builder()
                .id(entity.getId())
                .orderId(entity.getOrderId())
                .address(entity.getAddress())
                .status(entity.getStatus())
                .assignedAt(entity.getAssignedAt())
                .build();
    }
}
