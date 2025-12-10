package com.pizza.catalogpizzasms.application.service;

import com.pizza.catalogpizzasms.domain.model.Pizza;
import com.pizza.catalogpizzasms.domain.repository.PizzaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
@RequiredArgsConstructor
public class PizzaService {

    private final PizzaRepository pizzaRepository;

    public Flux<Pizza> findAll() {
        return Mono.fromCallable(pizzaRepository::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable);
    }

    public Mono<Pizza> findById(Long id) {
        return Mono.fromCallable(() -> pizzaRepository.findById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(optional -> optional.map(Mono::just).orElseGet(Mono::empty));
    }

    public Mono<Pizza> create(Pizza pizza) {
        return Mono.fromCallable(() -> pizzaRepository.save(pizza)).subscribeOn(Schedulers.boundedElastic());
    }
}
