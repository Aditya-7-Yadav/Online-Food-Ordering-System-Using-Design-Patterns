package com.sem6.dp.foodorder.payment;

import com.sem6.dp.foodorder.model.Order;

public final class UpiPaymentFactory extends PaymentFactory {
    @Override
    protected void validate(PaymentRequest request) {
        String upiId = request.getUpiId();
        if (upiId == null || upiId.trim().isEmpty()) {
            throw new IllegalArgumentException("UPI payment requires a valid upiId");
        }
    }

    @Override
    protected Payment doCreatePayment(Order order, PaymentRequest request) {
        return new UpiPayment(order.getId(), request.getUpiId().trim());
    }
}
