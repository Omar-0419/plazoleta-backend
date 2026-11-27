
package com.plazoleta.restaurants.domain.port.out;

import com.plazoleta.restaurants.domain.model.Restaurant;

public interface RestaurantRepositoryPort {

    Restaurant save(Restaurant restaurant);

    boolean existsByNit(String nit);

    boolean existsById(Long id);

    boolean existsByIdAndOwnerId(Long restaurantId, Long ownerId);
}
