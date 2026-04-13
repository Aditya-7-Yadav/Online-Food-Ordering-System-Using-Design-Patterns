package com.sem6.dp.foodorder.notification;

import com.sem6.dp.foodorder.model.Order;
import com.sem6.dp.foodorder.model.OrderStatus;

public interface OrderObserver {
    void onStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus);
}
