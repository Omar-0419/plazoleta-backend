package com.plazoleta.orders.domain.port.in;

import com.plazoleta.orders.domain.model.Order;
import com.plazoleta.orders.domain.model.OrderStatus;

public interface UpdateOrderStatusUseCase {

    Order updateStatus(Long orderId, OrderStatus newStatus,
                       Long userId, String role);
}