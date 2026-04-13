package com.sem6.dp.foodorder.service;

import com.sem6.dp.foodorder.menu.FoodItem;
import com.sem6.dp.foodorder.model.Order;
import com.sem6.dp.foodorder.model.OrderStatus;
import com.sem6.dp.foodorder.payment.PaymentRequest;
import com.sem6.dp.foodorder.payment.PaymentService;
import java.util.Objects;

public final class OrderService {
    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = Objects.requireNonNull(paymentService, "paymentService");
    }

    public void checkout(Order order, PaymentRequest paymentRequest) {
        Objects.requireNonNull(order, "order");
        Objects.requireNonNull(paymentRequest, "paymentRequest");

        if (order.getItems().isEmpty()) {
            throw new IllegalStateException("Cannot checkout an empty order");
        }

        System.out.println("\n=== CHECKOUT START ===");
        System.out.println("[Order] " + order.brief());
        printLineItems(order);

        // Observer Pattern in action: every status change triggers notifications to observers.
        order.updateStatus(OrderStatus.PLACED);

        boolean paid = paymentService.payForOrder(order, paymentRequest);
        if (!paid) {
            order.updateStatus(OrderStatus.PAYMENT_FAILED);
            System.out.println("=== CHECKOUT END (PAYMENT FAILED) ===\n");
            return;
        }

        order.updateStatus(OrderStatus.PAID);

        // Simulated restaurant workflow (kept simple for viva clarity)
        order.updateStatus(OrderStatus.PREPARING);
        order.updateStatus(OrderStatus.OUT_FOR_DELIVERY);
        order.updateStatus(OrderStatus.DELIVERED);

        System.out.println("=== CHECKOUT END ===\n");
    }

    private void printLineItems(Order order) {
        int index = 1;
        for (FoodItem item : order.getItems()) {
            System.out.println("  " + (index++) + ". " + item.getDescription()
                    + "  (INR " + String.format("%.2f", item.getCost()) + ")");
        }
        System.out.println("[Order] Total: INR " + String.format("%.2f", order.getTotalCost()));
    }
}
