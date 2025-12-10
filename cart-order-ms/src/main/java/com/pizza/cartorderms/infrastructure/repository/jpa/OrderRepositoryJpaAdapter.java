package com.pizza.cartorderms.infrastructure.repository.jpa;

import com.pizza.cartorderms.domain.model.Order;
import com.pizza.cartorderms.domain.model.OrderItem;
import com.pizza.cartorderms.domain.repository.OrderItemRepository;
import com.pizza.cartorderms.domain.repository.OrderRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderRepositoryJpaAdapter implements OrderRepository, OrderItemRepository {

    private final SpringOrderRepository orderRepository;
    private final SpringOrderItemRepository orderItemRepository;

    @Override
    public Order save(Order order) {
        OrderEntity entity = toOrderEntity(order);
        if (entity.getCreatedAt() == null) {
            entity.setCreatedAt(LocalDateTime.now());
        }
        OrderEntity saved = orderRepository.save(entity);
        List<OrderItem> items = order.getItems();
        if (items != null && !items.isEmpty()) {
            List<OrderItemEntity> entities = items.stream()
                    .map(i -> toOrderItemEntity(i, saved.getId()))
                    .collect(Collectors.toList());
            List<OrderItemEntity> savedItems = orderItemRepository.saveAll(entities);
            order.setItems(savedItems.stream().map(this::toOrderItem).collect(Collectors.toList()));
        }
        order.setId(saved.getId());
        order.setCreatedAt(saved.getCreatedAt());
        return order;
    }

    @Override
    public Optional<Order> findById(Long id) {
        Optional<OrderEntity> entity = orderRepository.findById(id);
        if (entity.isEmpty()) {
            return Optional.empty();
        }
        List<OrderItemEntity> items = orderItemRepository.findByOrderId(id);
        Order order = toOrder(entity.get(), items);
        return Optional.of(order);
    }

    @Override
    public List<OrderItem> saveAll(Iterable<OrderItem> items) {
        List<OrderItemEntity> entities = toOrderItemEntities(items);
        return orderItemRepository.saveAll(entities).stream().map(this::toOrderItem).collect(Collectors.toList());
    }

    @Override
    public List<OrderItem> findByOrderId(Long orderId) {
        return orderItemRepository.findByOrderId(orderId).stream().map(this::toOrderItem).collect(Collectors.toList());
    }

    private OrderEntity toOrderEntity(Order order) {
        return OrderEntity.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .build();
    }

    private Order toOrder(OrderEntity entity, List<OrderItemEntity> items) {
        List<OrderItem> orderItems = items.stream().map(this::toOrderItem).collect(Collectors.toList());
        return Order.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .totalAmount(entity.getTotalAmount())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .items(orderItems)
                .build();
    }

    private OrderItemEntity toOrderItemEntity(OrderItem item, Long orderId) {
        return OrderItemEntity.builder()
                .id(item.getId())
                .orderId(orderId)
                .pizzaId(item.getPizzaId())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .build();
    }

    private List<OrderItemEntity> toOrderItemEntities(Iterable<OrderItem> items) {
        List<OrderItemEntity> list = new java.util.ArrayList<>();
        for (OrderItem item : items) {
            list.add(toOrderItemEntity(item, item.getOrderId()));
        }
        return list;
    }

    private OrderItem toOrderItem(OrderItemEntity entity) {
        return OrderItem.builder()
                .id(entity.getId())
                .orderId(entity.getOrderId())
                .pizzaId(entity.getPizzaId())
                .quantity(entity.getQuantity())
                .unitPrice(entity.getUnitPrice())
                .build();
    }
}
