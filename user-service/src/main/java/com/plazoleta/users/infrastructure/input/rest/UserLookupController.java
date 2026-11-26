package com.plazoleta.users.infrastructure.input.rest;

import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.in.FindUserByIdUseCase;
import com.plazoleta.users.infrastructure.input.rest.dto.UserRoleResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserLookupController {

    private final FindUserByIdUseCase findUserByIdUseCase;

    public UserLookupController(FindUserByIdUseCase findUserByIdUseCase) {
        this.findUserByIdUseCase = findUserByIdUseCase;
    }

    @GetMapping("/{id}/role")
    public ResponseEntity<UserRoleResponse> findUserRole(
            @PathVariable Long id) {

        User user = findUserByIdUseCase.findById(id)
                .orElse(null);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        UserRoleResponse response = new UserRoleResponse(
                user.getId(),
                user.getRole().name()
        );

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}