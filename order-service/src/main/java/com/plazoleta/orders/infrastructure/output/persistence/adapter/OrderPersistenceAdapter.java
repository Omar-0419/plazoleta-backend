
package com.plazoleta.orders.infrastructure.output.persistence.adapter;

import com.plazoleta.orders.domain.model.Order;
import com.plazoleta.orders.domain.model.OrderItem;
import com.plazoleta.orders.domain.port.out.OrderRepositoryPort;
import com.plazoleta.orders.infrastructure.output.persistence.entity.OrderEntity;
import com.plazoleta.orders.infrastructure.output.persistence.entity.OrderItemEntity;
import com.plazoleta.orders.infrastructure.output.persistence.repository.OrderJpaRepository;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Optional;

@Component
public class OrderPersistenceAdapter implements OrderRepositoryPort {

    private final OrderJpaRepository repository;

    public OrderPersistenceAdapter(OrderJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Order save(Order order) {

        OrderEntity entity;

        // Actualizar un pedido existente
        if (order.getId() != null) {

            entity = repository.findWithItemsById(order.getId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Pedido no encontrado: " + order.getId()));

            entity.setStatus(order.getStatus());
            entity.setTotal(order.getTotal());

        } else {

            // Crear un pedido nuevo
            entity = new OrderEntity();

            entity.setCustomerId(order.getCustomerId());
            entity.setRestaurantId(order.getRestaurantId());
            entity.setStatus(order.getStatus());
            entity.setTotal(order.getTotal());
            entity.setCreatedAt(order.getCreatedAt());

            var items = new ArrayList<OrderItemEntity>();

            for (OrderItem item : order.getItems()) {
                OrderItemEntity itemEntity = new OrderItemEntity();

                itemEntity.setDishId(item.getDishId());
                itemEntity.setDishName(item.getDishName());
                itemEntity.setQuantity(item.getQuantity());
                itemEntity.setUnitPrice(item.getUnitPrice());
                itemEntity.setOrder(entity);

                items.add(itemEntity);
            }

            entity.setItems(items);
        }

        return toDomain(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> findById(Long id) {
        return repository.findWithItemsById(id).map(this::toDomain);
    }

    private Order toDomain(OrderEntity entity) {

        var items = entity.getItems().stream()
                .map(item -> new OrderItem(
                        item.getId(),
                        item.getDishId(),
                        item.getDishName(),
                        item.getQuantity(),
                        item.getUnitPrice()
                ))
                .toList();

        return new Order(
                entity.getId(),
                entity.getCustomerId(),
                entity.getRestaurantId(),
                entity.getStatus(),
                entity.getTotal(),
                entity.getCreatedAt(),
                items
        );
    }
}
