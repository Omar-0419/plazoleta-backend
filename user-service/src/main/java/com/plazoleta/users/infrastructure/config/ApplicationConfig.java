package com.plazoleta.users.infrastructure.config;

import com.plazoleta.users.application.usecase.CreateEmployeeService;
import com.plazoleta.users.application.usecase.CreateOwnerService;
import com.plazoleta.users.application.usecase.FindUserByIdService;
import com.plazoleta.users.domain.port.in.CreateEmployeeUseCase;
import com.plazoleta.users.domain.port.in.CreateOwnerUseCase;
import com.plazoleta.users.domain.port.in.FindUserByIdUseCase;
import com.plazoleta.users.domain.port.out.CreateOwnerRepositoryPort;
import com.plazoleta.users.domain.port.out.FindUserByIdRepositoryPort;
import com.plazoleta.users.domain.port.out.PasswordEncoderPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.plazoleta.users.application.usecase.LoginService;
import com.plazoleta.users.domain.port.in.LoginUseCase;
import com.plazoleta.users.domain.port.out.FindUserByEmailRepositoryPort;
import com.plazoleta.users.domain.port.out.PasswordEncoderPort;
import org.springframework.context.annotation.Bean;

import com.plazoleta.users.infrastructure.output.security.JwtService;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class ApplicationConfig {

    @Bean
    public CreateOwnerUseCase createOwnerUseCase(
            CreateOwnerRepositoryPort repository,
            PasswordEncoderPort passwordEncoder) {
        return new CreateOwnerService(repository, passwordEncoder);
    }

    @Bean
    public CreateEmployeeUseCase createEmployeeUseCase(
            CreateOwnerRepositoryPort repository,
            PasswordEncoderPort passwordEncoder) {
        return new CreateEmployeeService(repository, passwordEncoder);
    }

    @Bean
    public FindUserByIdUseCase findUserByIdUseCase(
            FindUserByIdRepositoryPort repository) {
        return new FindUserByIdService(repository);
    }

    @Bean
    public LoginUseCase loginUseCase(
            FindUserByEmailRepositoryPort findUserByEmailRepositoryPort,
            PasswordEncoderPort passwordEncoderPort
    ) {
        return new LoginService(
                findUserByEmailRepositoryPort,
                passwordEncoderPort
        );
    }

    @Bean
    public JwtService jwtService(
            @Value("${security.jwt.secret}") String jwtSecret
    ) {
        return new JwtService(jwtSecret);
    }
}
