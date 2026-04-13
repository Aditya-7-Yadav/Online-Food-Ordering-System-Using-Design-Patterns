package com.sem6.dp.foodorder.payment;

import com.sem6.dp.foodorder.model.Order;
import java.util.Objects;

// Factory Method Pattern: subclasses decide which Payment implementation to instantiate.
public abstract class PaymentFactory {
    public final Payment createPayment(Order order, PaymentRequest request) {
        Objects.requireNonNull(order, "order");
        Objects.requireNonNull(request, "request");

        validate(request);
        return doCreatePayment(order, request);
    }

    protected void validate(PaymentRequest request) {
        // default: no-op
    }

    protected abstract Payment doCreatePayment(Order order, PaymentRequest request);
}
