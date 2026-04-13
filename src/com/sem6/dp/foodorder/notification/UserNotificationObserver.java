package com.sem6.dp.foodorder.notification;

import com.sem6.dp.foodorder.model.Order;
import com.sem6.dp.foodorder.model.OrderStatus;
import com.sem6.dp.foodorder.model.User;
import java.util.Objects;

// Observer Pattern (Concrete Observer): simulates sending user notifications.
public final class UserNotificationObserver implements OrderObserver {
    private final User user;

    public UserNotificationObserver(User user) {
        this.user = Objects.requireNonNull(user, "user");
    }

    @Override
    public void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        System.out.println("[Notification -> USER] " + user.getName()
                + " | order=" + order.getId()
                + " | " + oldStatus + " -> " + newStatus);
    }
}
