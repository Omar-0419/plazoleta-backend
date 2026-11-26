package com.plazoleta.restaurants.application.usecase;

import com.plazoleta.restaurants.domain.model.Dish;
import com.plazoleta.restaurants.domain.port.in.CreateDishUseCase;
import com.plazoleta.restaurants.domain.port.out.DishRepositoryPort;
import com.plazoleta.restaurants.domain.port.out.RestaurantRepositoryPort;

public class CreateDishService implements CreateDishUseCase {

    private final DishRepositoryPort dishRepository;
    private final RestaurantRepositoryPort restaurantRepository;

    public CreateDishService(
            DishRepositoryPort dishRepository,
            RestaurantRepositoryPort restaurantRepository) {
        this.dishRepository = dishRepository;
        this.restaurantRepository = restaurantRepository;
    }

    @Override
    public Dish createDish(Dish dish) {

        if (dish == null) {
            throw new IllegalArgumentException("Los datos del plato son obligatorios");
        }

        if (dish.getName() == null || dish.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre del plato es obligatorio");
        }

        if (dish.getDescription() == null || dish.getDescription().isBlank()) {
            throw new IllegalArgumentException("La descripción es obligatoria");
        }

        if (dish.getPrice() == null || dish.getPrice().signum() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero");
        }

        if (dish.getRestaurantId() == null || dish.getRestaurantId() <= 0) {
            throw new IllegalArgumentException("El restaurante es obligatorio");
        }

        if (!restaurantRepository.existsById(dish.getRestaurantId())) {
            throw new IllegalArgumentException("El restaurante no existe");
        }

        dish.setActive(true);

        return dishRepository.save(dish);
    }
}