package com.sem6.dp.foodorder.payment;

import java.util.Objects;

public final class PaymentRequest {
    private final PaymentType type;

    // Optional fields depending on payment type
    private final String cardLast4;
    private final String upiId;

    private PaymentRequest(PaymentType type, String cardLast4, String upiId) {
        this.type = Objects.requireNonNull(type, "type");
        this.cardLast4 = cardLast4;
        this.upiId = upiId;
    }

    public static PaymentRequest forCard(String cardLast4) {
        return new PaymentRequest(PaymentType.CARD, cardLast4, null);
    }

    public static PaymentRequest forUpi(String upiId) {
        return new PaymentRequest(PaymentType.UPI, null, upiId);
    }

    public static PaymentRequest forCashOnDelivery() {
        return new PaymentRequest(PaymentType.CASH_ON_DELIVERY, null, null);
    }

    public PaymentType getType() {
        return type;
    }

    public String getCardLast4() {
        return cardLast4;
    }

    public String getUpiId() {
        return upiId;
    }
}
