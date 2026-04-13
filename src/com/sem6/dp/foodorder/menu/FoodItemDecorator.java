package com.sem6.dp.foodorder.menu;

import java.util.Objects;

// Decorator Pattern: wraps a FoodItem and adds extra responsibilities (addons).
public abstract class FoodItemDecorator implements FoodItem {
    protected final FoodItem baseItem;

    protected FoodItemDecorator(FoodItem baseItem) {
        this.baseItem = Objects.requireNonNull(baseItem, "baseItem");
    }
}
