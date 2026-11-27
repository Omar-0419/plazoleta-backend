
package com.plazoleta.orders.domain.port.out;

import java.util.Optional;

import com.plazoleta.orders.domain.model.Order;

public interface OrderRepositoryPort {

    Order save(Order order);

    Optional<Order> findById(Long id);
}
