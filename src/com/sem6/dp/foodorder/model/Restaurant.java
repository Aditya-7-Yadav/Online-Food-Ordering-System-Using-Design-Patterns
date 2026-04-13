package com.sem6.dp.foodorder.model;

import java.util.Objects;
import java.util.UUID;

public final class Restaurant {
    private final String id;
    private final String name;

    public Restaurant(String name) {
        this(UUID.randomUUID().toString(), name);
    }

    public Restaurant(String id, String name) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
