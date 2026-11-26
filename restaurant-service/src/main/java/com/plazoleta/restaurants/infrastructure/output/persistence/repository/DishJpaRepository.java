package com.plazoleta.restaurants.infrastructure.output.persistence.repository;

import com.plazoleta.restaurants.infrastructure.output.persistence.entity.DishEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DishJpaRepository extends JpaRepository<DishEntity, Long> {
}