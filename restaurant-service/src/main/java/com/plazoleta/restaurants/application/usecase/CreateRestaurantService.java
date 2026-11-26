package com.plazoleta.restaurants.application.usecase;

import com.plazoleta.restaurants.domain.model.Restaurant;
import com.plazoleta.restaurants.domain.port.in.CreateRestaurantUseCase;
import com.plazoleta.restaurants.domain.port.out.OwnerValidationPort;
import com.plazoleta.restaurants.domain.port.out.RestaurantRepositoryPort;

public class CreateRestaurantService implements CreateRestaurantUseCase {

    private final RestaurantRepositoryPort restaurantRepository;
    private final OwnerValidationPort ownerValidationPort;

    public CreateRestaurantService(
            RestaurantRepositoryPort restaurantRepository,
            OwnerValidationPort ownerValidationPort) {

        this.restaurantRepository = restaurantRepository;
        this.ownerValidationPort = ownerValidationPort;
    }

    @Override
    public Restaurant createRestaurant(Restaurant restaurant) {

        if (restaurant == null) {
            throw new IllegalArgumentException(
                    "Los datos del restaurante son obligatorios"
            );
        }

        if (restaurant.getOwnerId() == null || restaurant.getOwnerId() <= 0) {
            throw new IllegalArgumentException(
                    "El propietario es obligatorio"
            );
        }

        if (!ownerValidationPort.isOwner(restaurant.getOwnerId())) {
            throw new IllegalArgumentException(
                    "El usuario indicado no existe o no tiene rol OWNER"
            );
        }

        if (restaurantRepository.existsByNit(restaurant.getNit())) {
            throw new IllegalArgumentException(
                    "El NIT ya está registrado"
            );
        }

        return restaurantRepository.save(restaurant);
    }
}