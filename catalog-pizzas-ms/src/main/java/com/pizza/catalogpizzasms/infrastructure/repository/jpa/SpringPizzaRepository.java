package com.pizza.catalogpizzasms.infrastructure.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringPizzaRepository extends JpaRepository<PizzaEntity, Long> {
}
