package com.plazoleta.restaurants.application.usecase;

import com.plazoleta.restaurants.domain.model.Dish;
import com.plazoleta.restaurants.domain.port.in.FindDishUseCase;
import com.plazoleta.restaurants.domain.port.out.DishRepositoryPort;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class FindDishService implements FindDishUseCase {

    private final DishRepositoryPort dishRepositoryPort;

    public FindDishService(DishRepositoryPort dishRepositoryPort) {
        this.dishRepositoryPort = dishRepositoryPort;
    }

    @Override
    public Dish findById(Long id) {
        return dishRepositoryPort.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Plato no encontrado"
                ));
    }
}