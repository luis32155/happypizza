package com.pizza.catalogpizzasms.domain.repository;

import com.pizza.catalogpizzasms.domain.model.Pizza;
import java.util.List;
import java.util.Optional;

public interface PizzaRepository {
    List<Pizza> findAll();
    Optional<Pizza> findById(Long id);
    Pizza save(Pizza pizza);
}
