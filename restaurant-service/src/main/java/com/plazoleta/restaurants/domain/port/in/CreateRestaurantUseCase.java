package com.plazoleta.restaurants.domain.port.in;

import com.plazoleta.restaurants.domain.model.Restaurant;

public interface CreateRestaurantUseCase {
    Restaurant createRestaurant(Restaurant restaurant);
}