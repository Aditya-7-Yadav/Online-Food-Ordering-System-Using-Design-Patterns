package com.sem6.dp.foodorder.payment;

public interface Payment {
    String getName();

    boolean pay(double amount);
}
