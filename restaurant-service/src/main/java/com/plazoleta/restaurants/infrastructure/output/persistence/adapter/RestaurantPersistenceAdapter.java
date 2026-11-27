
package com.plazoleta.restaurants.infrastructure.output.persistence.adapter;

import com.plazoleta.restaurants.domain.model.Restaurant;
import com.plazoleta.restaurants.domain.port.out.RestaurantRepositoryPort;
import com.plazoleta.restaurants.infrastructure.output.persistence.entity.RestaurantEntity;
import com.plazoleta.restaurants.infrastructure.output.persistence.repository.RestaurantJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class RestaurantPersistenceAdapter implements RestaurantRepositoryPort {

    private final RestaurantJpaRepository restaurantJpaRepository;

    public RestaurantPersistenceAdapter(
            RestaurantJpaRepository restaurantJpaRepository) {
        this.restaurantJpaRepository = restaurantJpaRepository;
    }

    @Override
    public Restaurant save(Restaurant restaurant) {
        RestaurantEntity entity = new RestaurantEntity();

        entity.setName(restaurant.getName());
        entity.setNit(restaurant.getNit());
        entity.setAddress(restaurant.getAddress());
        entity.setPhone(restaurant.getPhone());
        entity.setLogoUrl(restaurant.getLogoUrl());
        entity.setOwnerId(restaurant.getOwnerId());

        RestaurantEntity saved = restaurantJpaRepository.save(entity);

        return new Restaurant(
                saved.getId(),
                saved.getName(),
                saved.getNit(),
                saved.getAddress(),
                saved.getPhone(),
                saved.getLogoUrl(),
                saved.getOwnerId()
        );
    }

    @Override
    public boolean existsByNit(String nit) {
        return restaurantJpaRepository.existsByNit(nit);
    }

    @Override
    public boolean existsById(Long id) {
        return restaurantJpaRepository.existsById(id);
    }

    @Override
    public boolean existsByIdAndOwnerId(Long restaurantId, Long ownerId) {
        return restaurantJpaRepository.existsByIdAndOwnerId(
                restaurantId, ownerId);
    }
}
