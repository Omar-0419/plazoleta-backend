package com.plazoleta.users.domain.port.in;

import com.plazoleta.users.domain.model.User;
import java.util.Optional;

public interface FindUserByIdUseCase {
    Optional<User> findById(Long id);
}