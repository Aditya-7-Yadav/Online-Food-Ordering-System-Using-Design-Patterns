package com.sem6.dp.foodorder.payment;

import java.util.Objects;

public final class CardPayment implements Payment {
    private final String orderId;
    private final String cardLast4;

    public CardPayment(String orderId, String cardLast4) {
        this.orderId = Objects.requireNonNull(orderId, "orderId");
        this.cardLast4 = Objects.requireNonNull(cardLast4, "cardLast4");
    }

    @Override
    public String getName() {
        return "Card(****" + cardLast4 + ")";
    }

    @Override
    public boolean pay(double amount) {
        // Demo rule: a card ending with 0000 is treated as declined.
        if ("0000".equals(cardLast4)) {
            System.out.println("[Payment] DECLINED: card ending " + cardLast4 + " | order=" + orderId);
            return false;
        }

        System.out.println("[Payment] SUCCESS: charged card ending " + cardLast4);
        return true;
    }
}
