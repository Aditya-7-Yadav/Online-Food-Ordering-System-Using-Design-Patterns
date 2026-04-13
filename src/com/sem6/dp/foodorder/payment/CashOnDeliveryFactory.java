package com.sem6.dp.foodorder.payment;

import com.sem6.dp.foodorder.model.Order;

public final class CashOnDeliveryFactory extends PaymentFactory {
    @Override
    protected Payment doCreatePayment(Order order, PaymentRequest request) {
        return new CashOnDelivery(order.getId());
    }
}
