package com.pizza.deliveryms.expose.web;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeliveryResponse {
    private Long id;
    private Long orderId;
    private String address;
    private String status;
    private LocalDateTime assignedAt;
}
