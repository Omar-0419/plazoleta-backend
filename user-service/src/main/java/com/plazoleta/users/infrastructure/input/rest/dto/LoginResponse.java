package com.plazoleta.users.infrastructure.input.rest.dto;

public record LoginResponse(
        String token,
        Long id,
        String email,
        String role
) {
}