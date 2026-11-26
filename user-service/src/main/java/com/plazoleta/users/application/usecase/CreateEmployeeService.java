package com.plazoleta.users.application.usecase;

import com.plazoleta.users.domain.model.Role;
import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.in.CreateEmployeeUseCase;
import com.plazoleta.users.domain.port.out.CreateOwnerRepositoryPort;
import com.plazoleta.users.domain.port.out.PasswordEncoderPort;

public class CreateEmployeeService implements CreateEmployeeUseCase {

    private final CreateOwnerRepositoryPort userRepository;
    private final PasswordEncoderPort passwordEncoder;

    public CreateEmployeeService(
            CreateOwnerRepositoryPort userRepository,
            PasswordEncoderPort passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User createEmployee(User employee) {

        if (employee == null) {
            throw new IllegalArgumentException("Los datos del empleado son obligatorios");
        }

        if (employee.getRestaurantId() == null || employee.getRestaurantId() <= 0) {
            throw new IllegalArgumentException("El restaurante es obligatorio");
        }

        if (userRepository.existsByEmail(employee.getEmail())) {
            throw new IllegalArgumentException("El correo electrónico ya está registrado");
        }

        if (userRepository.existsByIdentityDocument(employee.getIdentityDocument())) {
            throw new IllegalArgumentException("El documento de identidad ya está registrado");
        }

        employee.setRole(Role.EMPLOYEE);
        employee.setPassword(passwordEncoder.encode(employee.getPassword()));

        return userRepository.save(employee);
    }
}