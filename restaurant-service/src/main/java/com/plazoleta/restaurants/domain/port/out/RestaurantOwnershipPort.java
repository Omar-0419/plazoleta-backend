
package com.plazoleta.restaurants.domain.port.out;

public interface RestaurantOwnershipPort {

    boolean isOwnerOfRestaurant(Long ownerId, Long restaurantId);
}
