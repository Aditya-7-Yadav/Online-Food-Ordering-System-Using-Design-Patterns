package com.sem6.dp.foodorder.payment;

import java.util.Objects;

public final class UpiPayment implements Payment {
    private final String orderId;
    private final String upiId;

    public UpiPayment(String orderId, String upiId) {
        this.orderId = Objects.requireNonNull(orderId, "orderId");
        this.upiId = Objects.requireNonNull(upiId, "upiId");
    }

    @Override
    public String getName() {
        return "UPI(" + upiId + ")";
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("[Payment] SUCCESS: UPI collect approved | upiId=" + upiId + " | order=" + orderId);
        return true;
    }
}
