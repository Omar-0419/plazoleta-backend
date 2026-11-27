
package com.plazoleta.restaurants.infrastructure.output.persistence.repository;

import com.plazoleta.restaurants.infrastructure.output.persistence.entity.RestaurantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantJpaRepository
        extends JpaRepository<RestaurantEntity, Long> {

    boolean existsByNit(String nit);

    boolean existsByIdAndOwnerId(Long id, Long ownerId);
}
