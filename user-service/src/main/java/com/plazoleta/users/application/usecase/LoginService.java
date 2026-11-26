package com.plazoleta.users.application.usecase;

import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.in.LoginUseCase;
import com.plazoleta.users.domain.port.out.FindUserByEmailRepositoryPort;
import com.plazoleta.users.domain.port.out.PasswordEncoderPort;

public class LoginService implements LoginUseCase {

    private final FindUserByEmailRepositoryPort findUserByEmailRepositoryPort;
    private final PasswordEncoderPort passwordEncoderPort;

    public LoginService(
            FindUserByEmailRepositoryPort findUserByEmailRepositoryPort,
            PasswordEncoderPort passwordEncoderPort
    ) {
        this.findUserByEmailRepositoryPort = findUserByEmailRepositoryPort;
        this.passwordEncoderPort = passwordEncoderPort;
    }

    @Override
    public User login(String email, String password) {
        User user = findUserByEmailRepositoryPort.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!passwordEncoderPort.matches(password, user.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        return user;
    }
}