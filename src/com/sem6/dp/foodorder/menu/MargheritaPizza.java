package com.sem6.dp.foodorder.menu;

public final class MargheritaPizza implements FoodItem {
    @Override
    public String getDescription() {
        return "Margherita Pizza";
    }

    @Override
    public double getCost() {
        return 199.00;
    }
}
