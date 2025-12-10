package com.pizza.deliveryms.expose.web;

import com.pizza.deliveryms.application.service.DeliveryService;
import com.pizza.deliveryms.domain.model.DeliveryOrder;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/delivery")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @PostMapping
    public Mono<DeliveryResponse> assign(@RequestBody DeliveryRequest request) {
        return deliveryService.assign(request.getOrderId(), request.getAddress()).map(this::toResponse);
    }

    @GetMapping("/{orderId}")
    public Mono<DeliveryResponse> status(@PathVariable Long orderId) {
        return deliveryService.getByOrderId(orderId).map(this::toResponse);
    }

    private DeliveryResponse toResponse(DeliveryOrder deliveryOrder) {
        return DeliveryResponse.builder()
                .id(deliveryOrder.getId())
                .orderId(deliveryOrder.getOrderId())
                .address(deliveryOrder.getAddress())
                .status(deliveryOrder.getStatus())
                .assignedAt(deliveryOrder.getAssignedAt())
                .build();
    }
}
