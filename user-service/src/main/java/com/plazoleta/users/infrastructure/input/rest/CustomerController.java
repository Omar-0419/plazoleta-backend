package com.plazoleta.users.infrastructure.input.rest;

import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.in.CreateCustomerUseCase;
import com.plazoleta.users.infrastructure.input.rest.dto.CreateCustomerRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CreateCustomerUseCase createCustomerUseCase;

    public CustomerController(
            CreateCustomerUseCase createCustomerUseCase) {
        this.createCustomerUseCase = createCustomerUseCase;
    }

    @PostMapping
    public ResponseEntity<User> createCustomer(
            @Valid @RequestBody CreateCustomerRequest request) {

        User customer = new User();

        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setIdentityDocument(request.getIdentityDocument());
        customer.setPhone(request.getPhone());
        customer.setEmail(request.getEmail());
        customer.setPassword(request.getPassword());

        User createdCustomer =
                createCustomerUseCase.createCustomer(customer);

        createdCustomer.setPassword(null);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdCustomer);
    }
}