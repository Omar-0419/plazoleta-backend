package com.plazoleta.restaurants.infrastructure.output.client;

import com.plazoleta.restaurants.domain.port.out.OwnerValidationPort;
import com.plazoleta.restaurants.infrastructure.output.client.dto.UserRoleResponse;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class UserServiceClientAdapter implements OwnerValidationPort {

    private final RestClient restClient;

    public UserServiceClientAdapter(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public boolean isOwner(Long ownerId) {

        try {
            UserRoleResponse user = restClient.get()
                    .uri("/api/v1/users/{id}/role", ownerId)
                    .retrieve()
                    .body(UserRoleResponse.class);

            return user != null
                    && "OWNER".equalsIgnoreCase(user.getRole());

        } catch (HttpClientErrorException.NotFound exception) {
            return false;

        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comunicarse con user-service"
            );
        }
    }
}