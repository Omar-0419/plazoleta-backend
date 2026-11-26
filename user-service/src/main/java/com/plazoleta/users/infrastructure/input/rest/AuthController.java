package com.plazoleta.users.infrastructure.input.rest;

import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.in.LoginUseCase;
import com.plazoleta.users.infrastructure.input.rest.dto.LoginRequest;
import com.plazoleta.users.infrastructure.input.rest.dto.LoginResponse;
import com.plazoleta.users.infrastructure.output.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final LoginUseCase loginUseCase;
    private final JwtService jwtService;

    public AuthController(
            LoginUseCase loginUseCase,
            JwtService jwtService
    ) {
        this.loginUseCase = loginUseCase;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        User user = loginUseCase.login(
                request.email(),
                request.password()
        );

        String token = jwtService.generateToken(user);

        LoginResponse response = new LoginResponse(
                token,
                user.getId(),
                user.getEmail(),
                user.getRole().name()
        );

        return ResponseEntity.ok(response);
    }
}