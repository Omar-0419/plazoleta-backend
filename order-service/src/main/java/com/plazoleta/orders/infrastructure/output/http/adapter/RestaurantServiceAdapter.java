package com.plazoleta.orders.infrastructure.output.http.adapter;

import com.plazoleta.orders.domain.port.out.DishServicePort;
import com.plazoleta.orders.infrastructure.output.http.dto.DishResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RestaurantServiceAdapter implements DishServicePort {

    private final RestClient restClient;

    public RestaurantServiceAdapter(
            RestClient.Builder builder,
            @Value("${services.restaurant.base-url}") String baseUrl) {

        this.restClient = builder
                .baseUrl(baseUrl)
                .build();
    }

    @Override
    public DishResponse findDishById(Long dishId, String token) {

        return restClient.get()
                .uri("/api/v1/dishes/{id}", dishId)
                .header(HttpHeaders.AUTHORIZATION, token)
                .retrieve()
                .body(DishResponse.class);
    }
}