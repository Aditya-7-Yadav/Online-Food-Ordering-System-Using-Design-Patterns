package com.sem6.dp.foodorder.menu;

public final class FrenchFries implements FoodItem {
    @Override
    public String getDescription() {
        return "French Fries";
    }

    @Override
    public double getCost() {
        return 89.00;
    }
}
