package com.plazoleta.users.domain.port.out;

import java.util.Optional;

import com.plazoleta.users.domain.model.User;

public interface FindUserByIdRepositoryPort {
    Optional<User> findById(Long id);
}