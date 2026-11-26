package com.plazoleta.users.domain.port.in;

import com.plazoleta.users.domain.model.User;

public interface LoginUseCase {

    User login(String email, String password);
}