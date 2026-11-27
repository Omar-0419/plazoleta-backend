package com.plazoleta.restaurants.infrastructure.input.rest;

import com.plazoleta.restaurants.domain.model.Dish;
import com.plazoleta.restaurants.domain.port.in.CreateDishUseCase;
import com.plazoleta.restaurants.domain.port.in.FindDishUseCase;
import com.plazoleta.restaurants.infrastructure.input.rest.dto.CreateDishRequest;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/dishes")
public class DishController {

    private final CreateDishUseCase createDishUseCase;
    private final FindDishUseCase findDishUseCase;

    public DishController(
            CreateDishUseCase createDishUseCase,
            FindDishUseCase findDishUseCase
    ) {
        this.createDishUseCase = createDishUseCase;
        this.findDishUseCase = findDishUseCase;
    }

    @PostMapping
    public ResponseEntity<Dish> createDish(
            @Valid @RequestBody CreateDishRequest request) {

        Authentication authentication = SecurityContextHolder
                .getContext().getAuthentication();

        if (authentication == null
                || !(authentication.getDetails() instanceof Long ownerId)) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "No se pudo identificar al usuario autenticado");
        }

        Dish dish = new Dish(
                null,
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getImageUrl(),
                request.getRestaurantId(),
                true
        );

        Dish createdDish = createDishUseCase.createDish(dish, ownerId);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdDish);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dish> findDish(@PathVariable Long id) {
        return ResponseEntity.ok(findDishUseCase.findById(id));
    }
}