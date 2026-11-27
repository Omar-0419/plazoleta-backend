package com.plazoleta.orders.infrastructure.input.rest;

import com.plazoleta.orders.domain.model.Order;
import com.plazoleta.orders.domain.model.OrderItem;
import com.plazoleta.orders.domain.port.in.CreateOrderUseCase;
import com.plazoleta.orders.domain.port.in.UpdateOrderStatusUseCase;
import com.plazoleta.orders.infrastructure.input.rest.dto.CreateOrderRequest;
import com.plazoleta.orders.infrastructure.input.rest.dto.UpdateOrderStatusRequest;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final UpdateOrderStatusUseCase updateOrderStatusUseCase;

    public OrderController(
            CreateOrderUseCase createOrderUseCase,
            UpdateOrderStatusUseCase updateOrderStatusUseCase) {
        this.createOrderUseCase = createOrderUseCase;
        this.updateOrderStatusUseCase = updateOrderStatusUseCase;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(
            @Valid @RequestBody CreateOrderRequest request,
            @RequestHeader("Authorization") String token) {

        Authentication authentication = SecurityContextHolder
                .getContext().getAuthentication();

        if (authentication == null
                || !(authentication.getDetails() instanceof Long customerId)) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "No se pudo identificar al usuario");
        }

        List<OrderItem> items = request.getItems().stream()
                .map(item -> new OrderItem(
                        null, item.getDishId(), null,
                        item.getQuantity(), null))
                .toList();

        Order order = new Order(
                null, customerId, request.getRestaurantId(),
                null, null, null, items);

        Order createdOrder = createOrderUseCase.createOrder(order, token);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderStatusRequest request) {

        Authentication authentication = SecurityContextHolder
                .getContext().getAuthentication();

        if (authentication == null
                || !(authentication.getDetails() instanceof Long userId)) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "No se pudo identificar al usuario");
        }

        String role = authentication.getAuthorities().stream()
                .findFirst()
                .map(authority -> authority.getAuthority().replace("ROLE_", ""))
                .orElse("");

        Order updatedOrder = updateOrderStatusUseCase.updateStatus(
                id, request.getStatus(), userId, role);

        return ResponseEntity.ok(updatedOrder);
    }
}