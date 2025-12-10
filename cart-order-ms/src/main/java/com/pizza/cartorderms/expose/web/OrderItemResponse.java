package com.pizza.cartorderms.expose.web;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderItemResponse {
    private Long id;
    private Long pizzaId;
    private Integer quantity;
    private BigDecimal unitPrice;
}
