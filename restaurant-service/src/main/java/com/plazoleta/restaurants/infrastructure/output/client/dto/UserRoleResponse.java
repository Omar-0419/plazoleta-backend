package com.plazoleta.restaurants.infrastructure.output.client.dto;

public class UserRoleResponse {

    private Long id;
    private String role;

    public UserRoleResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}