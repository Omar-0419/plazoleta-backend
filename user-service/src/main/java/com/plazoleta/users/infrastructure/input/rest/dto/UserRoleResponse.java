package com.plazoleta.users.infrastructure.input.rest.dto;

public class UserRoleResponse {

    private Long id;
    private String role;

    public UserRoleResponse(Long id, String role) {
        this.id = id;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getRole() {
        return role;
    }
}