package com.plazoleta.orders.domain.port.out;

import com.plazoleta.orders.infrastructure.output.http.dto.DishResponse;

public interface DishServicePort {

    DishResponse findDishById(Long dishId, String token);
}