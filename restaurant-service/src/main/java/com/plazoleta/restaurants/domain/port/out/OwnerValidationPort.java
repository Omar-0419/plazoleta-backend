package com.plazoleta.restaurants.domain.port.out;

public interface OwnerValidationPort {
    boolean isOwner(Long ownerId);
}