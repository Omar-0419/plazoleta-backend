
package com.plazoleta.restaurants.infrastructure.config;

import com.plazoleta.restaurants.application.usecase.CreateDishService;
import com.plazoleta.restaurants.application.usecase.CreateRestaurantService;
import com.plazoleta.restaurants.domain.port.in.CreateDishUseCase;
import com.plazoleta.restaurants.domain.port.in.CreateRestaurantUseCase;
import com.plazoleta.restaurants.domain.port.out.DishRepositoryPort;
import com.plazoleta.restaurants.domain.port.out.OwnerValidationPort;
import com.plazoleta.restaurants.domain.port.out.RestaurantRepositoryPort;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public CreateRestaurantUseCase createRestaurantUseCase(
            RestaurantRepositoryPort restaurantRepository,
            OwnerValidationPort ownerValidationPort) {

        return new CreateRestaurantService(
                restaurantRepository,
                ownerValidationPort
        );
    }

    @Bean
    public CreateDishUseCase createDishUseCase(
            DishRepositoryPort dishRepository,
            RestaurantRepositoryPort restaurantRepository) {

        return new CreateDishService(
                dishRepository,
                restaurantRepository
        );
    }
}
