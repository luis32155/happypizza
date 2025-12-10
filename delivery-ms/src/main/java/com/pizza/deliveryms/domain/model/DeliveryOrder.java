package com.pizza.deliveryms.domain.model;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryOrder {
    private Long id;
    private Long orderId;
    private String address;
    private String status;
    private LocalDateTime assignedAt;
}
