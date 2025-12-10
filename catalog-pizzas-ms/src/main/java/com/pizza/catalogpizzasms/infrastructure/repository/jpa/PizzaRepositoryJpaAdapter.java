package com.pizza.catalogpizzasms.infrastructure.repository.jpa;

import com.pizza.catalogpizzasms.domain.model.Pizza;
import com.pizza.catalogpizzasms.domain.repository.PizzaRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PizzaRepositoryJpaAdapter implements PizzaRepository {

    private final SpringPizzaRepository repository;

    @Override
    public List<Pizza> findAll() {
        return repository.findAll().stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<Pizza> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Pizza save(Pizza pizza) {
        PizzaEntity entity = toEntity(pizza);
        return toDomain(repository.save(entity));
    }

    private Pizza toDomain(PizzaEntity entity) {
        return Pizza.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .active(entity.getActive())
                .build();
    }

    private PizzaEntity toEntity(Pizza pizza) {
        return PizzaEntity.builder()
                .id(pizza.getId())
                .name(pizza.getName())
                .description(pizza.getDescription())
                .price(pizza.getPrice())
                .active(pizza.getActive())
                .build();
    }
}
