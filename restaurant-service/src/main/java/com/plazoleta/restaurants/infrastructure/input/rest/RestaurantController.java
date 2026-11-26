package com.plazoleta.restaurants.infrastructure.input.rest;

import com.plazoleta.restaurants.domain.model.Restaurant;
import com.plazoleta.restaurants.domain.port.in.CreateRestaurantUseCase;
import com.plazoleta.restaurants.infrastructure.input.rest.dto.CreateRestaurantRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/restaurants")
public class RestaurantController {

    private final CreateRestaurantUseCase createRestaurantUseCase;

    public RestaurantController(CreateRestaurantUseCase createRestaurantUseCase) {
        this.createRestaurantUseCase = createRestaurantUseCase;
    }

    @PostMapping
    public ResponseEntity<Restaurant> createRestaurant(
            @Valid @RequestBody CreateRestaurantRequest request) {

        Restaurant restaurant = new Restaurant(
                null,
                request.getName(),
                request.getNit(),
                request.getAddress(),
                request.getPhone(),
                request.getLogoUrl(),
                request.getOwnerId()
        );

        Restaurant createdRestaurant =
                createRestaurantUseCase.createRestaurant(restaurant);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdRestaurant);
    }
}