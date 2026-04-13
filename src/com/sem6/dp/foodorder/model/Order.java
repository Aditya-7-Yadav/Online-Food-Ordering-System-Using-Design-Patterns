package com.sem6.dp.foodorder.model;

import com.sem6.dp.foodorder.menu.FoodItem;
import com.sem6.dp.foodorder.notification.OrderObserver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class Order {
    private final String id;
    private final User user;
    private final Restaurant restaurant;
    private final List<FoodItem> items = new ArrayList<>();

    // Observer Pattern (Subject): interested parties subscribe to status updates.
    private final List<OrderObserver> observers = new ArrayList<>();

    private OrderStatus status;

    public Order(User user, Restaurant restaurant) {
        this(UUID.randomUUID().toString(), user, restaurant);
    }

    public Order(String id, User user, Restaurant restaurant) {
        this.id = Objects.requireNonNull(id, "id");
        this.user = Objects.requireNonNull(user, "user");
        this.restaurant = Objects.requireNonNull(restaurant, "restaurant");
        this.status = OrderStatus.CREATED;
    }

    public String getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void addItem(FoodItem item) {
        items.add(Objects.requireNonNull(item, "item"));
    }

    public List<FoodItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getTotalCost() {
        double total = 0.0;
        for (FoodItem item : items) {
            total += item.getCost();
        }
        return total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void registerObserver(OrderObserver observer) {
        observers.add(Objects.requireNonNull(observer, "observer"));
    }

    public void unregisterObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    public void updateStatus(OrderStatus newStatus) {
        Objects.requireNonNull(newStatus, "newStatus");

        OrderStatus oldStatus = this.status;
        this.status = newStatus;

        if (oldStatus != newStatus) {
            notifyObservers(oldStatus, newStatus);
        }
    }

    private void notifyObservers(OrderStatus oldStatus, OrderStatus newStatus) {
        // Defensive copy allows observers to unregister safely during notification.
        List<OrderObserver> snapshot = new ArrayList<>(observers);
        for (OrderObserver observer : snapshot) {
            observer.onStatusChanged(this, oldStatus, newStatus);
        }
    }

    public String brief() {
        return "Order{" +
                "id='" + id + '\'' +
                ", user='" + user.getName() + '\'' +
                ", restaurant='" + restaurant.getName() + '\'' +
                ", total=INR " + String.format("%.2f", getTotalCost()) +
                '}';
    }
}
