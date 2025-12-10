package com.pizza.catalogpizzasms.expose.web;

import com.pizza.catalogpizzasms.application.service.PizzaService;
import com.pizza.catalogpizzasms.domain.model.Pizza;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/pizzas")
@RequiredArgsConstructor
public class PizzaController {

    private final PizzaService pizzaService;

    @GetMapping
    public Flux<PizzaResponse> list() {
        return pizzaService.findAll().map(this::toResponse);
    }

    @GetMapping("/{id}")
    public Mono<PizzaResponse> get(@PathVariable Long id) {
        return pizzaService.findById(id).map(this::toResponse);
    }

    @PostMapping
    public Mono<PizzaResponse> create(@RequestBody PizzaRequest request) {
        Pizza pizza = Pizza.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .active(request.getActive())
                .build();
        return pizzaService.create(pizza).map(this::toResponse);
    }

    private PizzaResponse toResponse(Pizza pizza) {
        return PizzaResponse.builder()
                .id(pizza.getId())
                .name(pizza.getName())
                .description(pizza.getDescription())
                .price(pizza.getPrice())
                .active(pizza.getActive())
                .build();
    }
}
