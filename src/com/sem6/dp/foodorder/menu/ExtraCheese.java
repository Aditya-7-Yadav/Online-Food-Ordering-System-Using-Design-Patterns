package com.sem6.dp.foodorder.menu;

public final class ExtraCheese extends FoodItemDecorator {
    public ExtraCheese(FoodItem baseItem) {
        super(baseItem);
    }

    @Override
    public String getDescription() {
        return baseItem.getDescription() + " + Extra Cheese";
    }

    @Override
    public double getCost() {
        return baseItem.getCost() + 30.00;
    }
}
