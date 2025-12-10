package com.pizza.paymentsms.expose.web;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class PaymentRequest {
    private Long orderId;
    private BigDecimal amount;
    private String method;
}
