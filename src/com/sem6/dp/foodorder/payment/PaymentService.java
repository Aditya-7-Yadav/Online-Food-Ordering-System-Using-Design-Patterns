package com.sem6.dp.foodorder.payment;

import com.sem6.dp.foodorder.model.Order;
import java.util.Objects;

public final class PaymentService {
    private final PaymentFactoryRegistry registry;

    public PaymentService(PaymentFactoryRegistry registry) {
        this.registry = Objects.requireNonNull(registry, "registry");
    }

    public boolean payForOrder(Order order, PaymentRequest request) {
        Objects.requireNonNull(order, "order");
        Objects.requireNonNull(request, "request");

        PaymentFactory factory = registry.getFactory(request.getType());
        Payment payment = factory.createPayment(order, request);

        System.out.println("[Payment] method=" + payment.getName()
                + " | order=" + order.getId()
            + " | amount=INR " + String.format("%.2f", order.getTotalCost()));

        return payment.pay(order.getTotalCost());
    }
}
