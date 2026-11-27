package com.plazoleta.restaurants.domain.port.in;

import com.plazoleta.restaurants.domain.model.Dish;

public interface CreateDishUseCase {

    Dish createDish(Dish dish, Long ownerId);
}
