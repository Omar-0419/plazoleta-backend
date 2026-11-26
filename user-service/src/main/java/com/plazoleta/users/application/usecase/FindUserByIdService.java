package com.plazoleta.users.application.usecase;

import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.in.FindUserByIdUseCase;
import com.plazoleta.users.domain.port.out.FindUserByIdRepositoryPort;

import java.util.Optional;

public class FindUserByIdService implements FindUserByIdUseCase {

    private final FindUserByIdRepositoryPort repository;

    public FindUserByIdService(FindUserByIdRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Optional<User> findById(Long id) {
        return repository.findById(id);
    }
}