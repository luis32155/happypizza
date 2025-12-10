package com.pizza.catalogpizzasms.expose.web;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class PizzaRequest {
    private String name;
    private String description;
    private BigDecimal price;
    private Boolean active;
}
