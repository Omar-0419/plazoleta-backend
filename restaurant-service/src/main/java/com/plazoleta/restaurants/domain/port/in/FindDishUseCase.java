package com.plazoleta.restaurants.domain.port.in;

import com.plazoleta.restaurants.domain.model.Dish;

public interface FindDishUseCase {

    Dish findById(Long id);
}