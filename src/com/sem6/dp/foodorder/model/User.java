package com.sem6.dp.foodorder.model;

import java.util.Objects;
import java.util.UUID;

public final class User {
    private final String id;
    private final String name;
    private final String phone;
    private final String email;

    public User(String name, String phone, String email) {
        this(UUID.randomUUID().toString(), name, phone, email);
    }

    public User(String id, String name, String phone, String email) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
        this.phone = Objects.requireNonNull(phone, "phone");
        this.email = Objects.requireNonNull(email, "email");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }
}
