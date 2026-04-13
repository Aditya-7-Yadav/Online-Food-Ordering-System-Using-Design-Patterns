package com.sem6.dp.foodorder.notification;

import com.sem6.dp.foodorder.model.Order;
import com.sem6.dp.foodorder.model.OrderStatus;
import com.sem6.dp.foodorder.model.Restaurant;
import java.util.Objects;

// Observer Pattern (Concrete Observer): simulates restaurant-side notifications.
public final class RestaurantNotificationObserver implements OrderObserver {
    private final Restaurant restaurant;

    public RestaurantNotificationObserver(Restaurant restaurant) {
        this.restaurant = Objects.requireNonNull(restaurant, "restaurant");
    }

    @Override
    public void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        System.out.println("[Notification -> RESTAURANT] " + restaurant.getName()
                + " | order=" + order.getId()
                + " | " + oldStatus + " -> " + newStatus);
    }
}
