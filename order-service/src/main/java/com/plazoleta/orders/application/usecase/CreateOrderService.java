package com.plazoleta.orders.application.usecase;

import com.plazoleta.orders.domain.model.Order;
import com.plazoleta.orders.domain.model.OrderItem;
import com.plazoleta.orders.domain.model.OrderStatus;
import com.plazoleta.orders.domain.port.in.CreateOrderUseCase;
import com.plazoleta.orders.domain.port.out.DishServicePort;
import com.plazoleta.orders.domain.port.out.OrderRepositoryPort;
import com.plazoleta.orders.infrastructure.output.http.dto.DishResponse;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.client.RestClientResponseException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CreateOrderService implements CreateOrderUseCase {

    private final OrderRepositoryPort orderRepositoryPort;
    private final DishServicePort dishServicePort;

    public CreateOrderService(
            OrderRepositoryPort orderRepositoryPort,
            DishServicePort dishServicePort) {

        this.orderRepositoryPort = orderRepositoryPort;
        this.dishServicePort = dishServicePort;
    }

    @Override
    public Order createOrder(Order order, String token) {

        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El pedido debe tener al menos un plato");
        }

        List<OrderItem> validatedItems = new ArrayList<>();

        for (OrderItem requestedItem : order.getItems()) {

            DishResponse dish;

            try {
                dish = dishServicePort.findDishById(
                        requestedItem.getDishId(),
                        token
                );
            } catch (RestClientResponseException ex) {

                if (ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Uno de los platos solicitados no existe");
                }

                throw new ResponseStatusException(
                        HttpStatus.SERVICE_UNAVAILABLE,
                        "No fue posible consultar restaurant-service");
            }

            if (dish == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Restaurant-service devolvió una respuesta vacía");
            }

            if (!Boolean.TRUE.equals(dish.getActive())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El plato " + dish.getName() + " no está disponible");
            }

            if (!order.getRestaurantId().equals(dish.getRestaurantId())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Todos los platos deben pertenecer al restaurante seleccionado");
            }

            if (requestedItem.getQuantity() == null
                    || requestedItem.getQuantity() <= 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Las cantidades deben ser mayores que cero");
            }

            OrderItem item = new OrderItem(
                    null,
                    dish.getId(),
                    dish.getName(),
                    requestedItem.getQuantity(),
                    dish.getPrice()
            );

            validatedItems.add(item);
        }

        order.setItems(validatedItems);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());

        order.calculateTotal();

        return orderRepositoryPort.save(order);
    }
}