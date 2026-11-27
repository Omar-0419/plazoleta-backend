package com.plazoleta.orders.application.usecase;

import com.plazoleta.orders.domain.model.Order;
import com.plazoleta.orders.domain.model.OrderStatus;
import com.plazoleta.orders.domain.port.in.UpdateOrderStatusUseCase;
import com.plazoleta.orders.domain.port.out.OrderRepositoryPort;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UpdateOrderStatusService implements UpdateOrderStatusUseCase {

    private final OrderRepositoryPort orderRepositoryPort;

    public UpdateOrderStatusService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order updateStatus(Long orderId, OrderStatus newStatus,
                              Long userId, String role) {

        Order order = orderRepositoryPort.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pedido no encontrado"));

        OrderStatus current = order.getStatus();

        if ("EMPLOYEE".equals(role)) {
            if (current == OrderStatus.PENDING
                    && newStatus == OrderStatus.PREPARING) {
                // Transición válida
            } else if (current == OrderStatus.PREPARING
                    && newStatus == OrderStatus.READY) {
                // Transición válida
            } else {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Transición no permitida para empleado");
            }

        } else if ("CUSTOMER".equals(role)) {

            if (!order.getCustomerId().equals(userId)) {
                throw new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "El pedido no pertenece al cliente");
            }

            boolean cancel = current == OrderStatus.PENDING
                    && newStatus == OrderStatus.CANCELED;

            boolean deliver = current == OrderStatus.READY
                    && newStatus == OrderStatus.DELIVERED;

            if (!cancel && !deliver) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Transición no permitida para cliente");
            }

        } else {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Rol no autorizado");
        }

        order.setStatus(newStatus);
        return orderRepositoryPort.save(order);
    }
}