package com.sem6.dp.foodorder.payment;

import com.sem6.dp.foodorder.model.Order;

public final class CardPaymentFactory extends PaymentFactory {
    @Override
    protected void validate(PaymentRequest request) {
        String last4 = request.getCardLast4();
        if (last4 == null || last4.trim().length() != 4) {
            throw new IllegalArgumentException("CARD payment requires cardLast4 (4 digits)");
        }
    }

    @Override
    protected Payment doCreatePayment(Order order, PaymentRequest request) {
        return new CardPayment(order.getId(), request.getCardLast4().trim());
    }
}
