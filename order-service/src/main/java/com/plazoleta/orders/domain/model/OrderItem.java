
package com.plazoleta.orders.domain.model;

import java.math.BigDecimal;

public class OrderItem {

    private Long id;
    private Long dishId;
    private String dishName;
    private Integer quantity;
    private BigDecimal unitPrice;

    public OrderItem() {
    }

    public OrderItem(
            Long id,
            Long dishId,
            String dishName,
            Integer quantity,
            BigDecimal unitPrice) {
        this.id = id;
        this.dishId = dishId;
        this.dishName = dishName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getDishId() { return dishId; }
    public void setDishId(Long dishId) { this.dishId = dishId; }

    public String getDishName() { return dishName; }
    public void setDishName(String dishName) { this.dishName = dishName; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
}
