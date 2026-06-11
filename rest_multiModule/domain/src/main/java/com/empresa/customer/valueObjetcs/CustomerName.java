package com.empresa.customer.valueObjetcs;

import java.util.Objects;

public record CustomerName(String value) {
    public CustomerName {
        Objects.requireNonNull(value, "name cannot be null");
        if(value.isBlank()){
            throw new IllegalArgumentException("name cannot be blank");
        }
        if (value.length() > 80) throw new IllegalArgumentException("name too long (max 80)");

    }
}
