package com.sem6.dp.foodorder.payment;

import java.util.Objects;

public final class CashOnDelivery implements Payment {
    private final String orderId;

    public CashOnDelivery(String orderId) {
        this.orderId = Objects.requireNonNull(orderId, "orderId");
    }

    @Override
    public String getName() {
        return "Cash On Delivery";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("[Payment] COD selected. Collect cash at delivery | order=" + orderId);
        return true;
    }
}
