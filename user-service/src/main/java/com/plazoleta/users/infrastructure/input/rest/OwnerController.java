
package com.plazoleta.users.infrastructure.input.rest;

import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.in.CreateOwnerUseCase;
import com.plazoleta.users.infrastructure.input.rest.dto.CreateOwnerRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/owners")
public class OwnerController {

    private final CreateOwnerUseCase createOwnerUseCase;

    public OwnerController(CreateOwnerUseCase createOwnerUseCase) {
        this.createOwnerUseCase = createOwnerUseCase;
    }

    @PostMapping
    public ResponseEntity<User> createOwner(
            @Valid @RequestBody CreateOwnerRequest request) {

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setIdentityDocument(request.getIdentityDocument());
        user.setPhone(request.getPhone());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User createdOwner = createOwnerUseCase.createOwner(user);

        createdOwner.setPassword(null);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdOwner);
    }
}
