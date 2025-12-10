package com.pizza.cartorderms.application.service;

import com.pizza.cartorderms.domain.model.Order;
import com.pizza.cartorderms.domain.model.OrderItem;
import com.pizza.cartorderms.domain.repository.OrderRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Mono<Order> createOrder(Long userId, List<OrderItem> items) {
        return Mono.fromCallable(() -> {
            BigDecimal total = items.stream()
                    .map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            Order order = Order.builder()
                    .userId(userId)
                    .items(items)
                    .status("CREATED")
                    .totalAmount(total)
                    .createdAt(LocalDateTime.now())
                    .build();
            return orderRepository.save(order);
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Order> getOrder(Long id) {
        return Mono.fromCallable(() -> orderRepository.findById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(optional -> optional.map(Mono::just).orElseGet(Mono::empty));
    }
}
