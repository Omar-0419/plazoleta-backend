package com.plazoleta.users.application.usecase;

import com.plazoleta.users.domain.model.Role;
import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.in.CreateCustomerUseCase;
import com.plazoleta.users.domain.port.out.CreateOwnerRepositoryPort;
import com.plazoleta.users.domain.port.out.PasswordEncoderPort;
import org.springframework.stereotype.Service;

@Service
public class CreateCustomerService implements CreateCustomerUseCase {

    private final CreateOwnerRepositoryPort userRepository;
    private final PasswordEncoderPort passwordEncoder;

    public CreateCustomerService(
            CreateOwnerRepositoryPort userRepository,
            PasswordEncoderPort passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User createCustomer(User user) {

        if (user == null) {
            throw new IllegalArgumentException(
                    "Los datos del cliente son obligatorios"
            );
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException(
                    "El correo electrónico ya está registrado"
            );
        }

        if (userRepository.existsByIdentityDocument(
                user.getIdentityDocument())) {

            throw new IllegalArgumentException(
                    "El documento de identidad ya está registrado"
            );
        }

        user.setRole(Role.CUSTOMER);
        user.setRestaurantId(null);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }
}