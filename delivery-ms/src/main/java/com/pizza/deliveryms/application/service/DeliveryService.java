package com.pizza.deliveryms.application.service;

import com.pizza.deliveryms.domain.model.DeliveryOrder;
import com.pizza.deliveryms.domain.repository.DeliveryOrderRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryOrderRepository repository;

    public Mono<DeliveryOrder> assign(Long orderId, String address) {
        return Mono.fromCallable(() -> {
            DeliveryOrder deliveryOrder = DeliveryOrder.builder()
                    .orderId(orderId)
                    .address(address)
                    .status("ASSIGNED")
                    .assignedAt(LocalDateTime.now())
                    .build();
            return repository.save(deliveryOrder);
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<DeliveryOrder> getByOrderId(Long orderId) {
        return Mono.fromCallable(() -> repository.findByOrderId(orderId))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(optional -> optional.map(Mono::just).orElseGet(Mono::empty));
    }
}
