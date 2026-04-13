package com.sem6.dp.foodorder.menu;

public final class AddColdDrink extends FoodItemDecorator {
    public AddColdDrink(FoodItem baseItem) {
        super(baseItem);
    }

    @Override
    public String getDescription() {
        return baseItem.getDescription() + " + Cold Drink";
    }

    @Override
    public double getCost() {
        return baseItem.getCost() + 40.00;
    }
}
