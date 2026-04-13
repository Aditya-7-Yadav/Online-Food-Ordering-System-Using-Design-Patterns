package com.sem6.dp.foodorder.menu;

public final class VegBurger implements FoodItem {
    @Override
    public String getDescription() {
        return "Veg Burger";
    }

    @Override
    public double getCost() {
        return 129.00;
    }
}
