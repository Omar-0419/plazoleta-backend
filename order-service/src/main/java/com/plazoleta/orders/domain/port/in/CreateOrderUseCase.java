package com.plazoleta.orders.domain.port.in;

import com.plazoleta.orders.domain.model.Order;

public interface CreateOrderUseCase {

    Order createOrder(Order order, String token);
}