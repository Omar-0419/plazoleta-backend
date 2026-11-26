package com.plazoleta.users.domain.port.out;

import java.util.Optional;

import com.plazoleta.users.domain.model.User;

public interface FindUserByEmailRepositoryPort {

    Optional<User> findByEmail(String email);
}