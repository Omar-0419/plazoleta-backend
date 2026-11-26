package com.plazoleta.users.infrastructure.input.rest;

import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.in.CreateEmployeeUseCase;
import com.plazoleta.users.infrastructure.input.rest.dto.CreateEmployeeRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final CreateEmployeeUseCase createEmployeeUseCase;

    public EmployeeController(CreateEmployeeUseCase createEmployeeUseCase) {
        this.createEmployeeUseCase = createEmployeeUseCase;
    }

    @PostMapping
    public ResponseEntity<User> createEmployee(
            @Valid @RequestBody CreateEmployeeRequest request) {

        User employee = new User(
                null,
                request.getFirstName(),
                request.getLastName(),
                request.getIdentityDocument(),
                request.getPhone(),
                request.getEmail(),
                null,
                request.getPassword(),
                request.getRestaurantId()
        );

        User createdEmployee = createEmployeeUseCase.createEmployee(employee);
        createdEmployee.setPassword(null);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }
}