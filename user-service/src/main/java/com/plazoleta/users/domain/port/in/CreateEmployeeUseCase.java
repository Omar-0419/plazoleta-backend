package com.plazoleta.users.domain.port.in;

import com.plazoleta.users.domain.model.User;

public interface CreateEmployeeUseCase {
    User createEmployee(User employee);
}