package com.sem6.dp.foodorder.menu;

public final class ExtraSpicy extends FoodItemDecorator {
    public ExtraSpicy(FoodItem baseItem) {
        super(baseItem);
    }

    @Override
    public String getDescription() {
        return baseItem.getDescription() + " + Extra Spicy";
    }

    @Override
    public double getCost() {
        return baseItem.getCost() + 10.00;
    }
}
