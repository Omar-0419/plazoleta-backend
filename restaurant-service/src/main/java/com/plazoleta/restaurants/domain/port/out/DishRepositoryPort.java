package com.plazoleta.restaurants.domain.port.out;

import com.plazoleta.restaurants.domain.model.Dish;

public interface DishRepositoryPort {

    Dish save(Dish dish);

    boolean existsById(Long id);
}