package com.pizza.catalogpizzasms.expose.web;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PizzaResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Boolean active;
}
