package com.empresa.customer.valueObjetcs;

public record CustomerId(Long value) {

    public CustomerId {
        if (value != null && value <= 0) {
            throw new IllegalArgumentException("CustomerId must be positive");
        }
    }
}

