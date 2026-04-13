package com.sem6.dp.foodorder.payment;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public final class PaymentFactoryRegistry {
    private final Map<PaymentType, PaymentFactory> factories;

    public PaymentFactoryRegistry(Map<PaymentType, PaymentFactory> factories) {
        Objects.requireNonNull(factories, "factories");
        this.factories = new EnumMap<>(PaymentType.class);
        this.factories.putAll(factories);
    }

    public static PaymentFactoryRegistry defaultRegistry() {
        Map<PaymentType, PaymentFactory> map = new EnumMap<>(PaymentType.class);
        map.put(PaymentType.CARD, new CardPaymentFactory());
        map.put(PaymentType.UPI, new UpiPaymentFactory());
        map.put(PaymentType.CASH_ON_DELIVERY, new CashOnDeliveryFactory());
        return new PaymentFactoryRegistry(map);
    }

    public PaymentFactory getFactory(PaymentType type) {
        PaymentFactory factory = factories.get(type);
        if (factory == null) {
            throw new IllegalArgumentException("No PaymentFactory registered for type=" + type);
        }
        return factory;
    }
}
