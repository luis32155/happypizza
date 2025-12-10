package com.pizza.deliveryms.expose.web;

import lombok.Data;

@Data
public class DeliveryRequest {
    private Long orderId;
    private String address;
}
