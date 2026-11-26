package com.plazoleta.restaurants.infrastructure.input.rest;

import com.plazoleta.restaurants.domain.model.Dish;
import com.plazoleta.restaurants.domain.port.in.CreateDishUseCase;
import com.plazoleta.restaurants.infrastructure.input.rest.dto.CreateDishRequest;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/dishes")
public class DishController {

    private final CreateDishUseCase createDishUseCase;

    public DishController(CreateDishUseCase createDishUseCase) {
        this.createDishUseCase = createDishUseCase;
    }

    @PostMapping
    public ResponseEntity<Dish> createDish(
            @Valid @RequestBody CreateDishRequest request) {

        Dish dish = new Dish(
                null,
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getImageUrl(),
                request.getRestaurantId(),
                true
        );

        Dish createdDish = createDishUseCase.createDish(dish);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdDish);
    }
}