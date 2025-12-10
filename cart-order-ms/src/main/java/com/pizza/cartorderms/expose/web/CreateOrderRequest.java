package com.pizza.cartorderms.expose.web;

import java.math.BigDecimal;
import java.util.List;
import lombok.Data;

@Data
public class CreateOrderRequest {
    private Long userId;
    private List<OrderItemRequest> items;
}

@Data
class OrderItemRequest {
    private Long pizzaId;
    private Integer quantity;
    private BigDecimal unitPrice;
}
