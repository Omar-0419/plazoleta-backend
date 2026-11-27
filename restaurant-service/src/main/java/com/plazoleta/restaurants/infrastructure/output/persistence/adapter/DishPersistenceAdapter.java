package com.plazoleta.restaurants.infrastructure.output.persistence.adapter;

import com.plazoleta.restaurants.domain.model.Dish;
import com.plazoleta.restaurants.domain.port.out.DishRepositoryPort;
import com.plazoleta.restaurants.infrastructure.output.persistence.entity.DishEntity;
import com.plazoleta.restaurants.infrastructure.output.persistence.repository.DishJpaRepository;

import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DishPersistenceAdapter implements DishRepositoryPort {

    private final DishJpaRepository dishJpaRepository;

    public DishPersistenceAdapter(DishJpaRepository dishJpaRepository) {
        this.dishJpaRepository = dishJpaRepository;
    }

    @Override
    public Dish save(Dish dish) {

        DishEntity entity = new DishEntity();

        entity.setName(dish.getName());
        entity.setDescription(dish.getDescription());
        entity.setPrice(dish.getPrice());
        entity.setImageUrl(dish.getImageUrl());
        entity.setRestaurantId(dish.getRestaurantId());
        entity.setActive(dish.getActive());

        DishEntity saved = dishJpaRepository.save(entity);

        return mapToDomain(saved);
    }

    @Override
    public boolean existsById(Long id) {
        return dishJpaRepository.existsById(id);
    }

    private Dish mapToDomain(DishEntity entity) {
        return new Dish(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getImageUrl(),
                entity.getRestaurantId(),
                entity.getActive()
        );
    }

    @Override
    public Optional<Dish> findById(Long id) {
        return dishJpaRepository.findById(id)
                .map(this::mapToDomain);
    }
}
