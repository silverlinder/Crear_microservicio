package com.empresa.customer.valueObjetcs;

import java.util.Objects;
import java.util.regex.Pattern;

public record CustomerEmail(String value) {

    public static final Pattern EMAIL_VALIDE = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public CustomerEmail {
        Objects.requireNonNull(value, "email cannot be null");
        String satinized = value.trim().toLowerCase();

        if(!EMAIL_VALIDE.matcher(satinized).matches()){
            throw new IllegalArgumentException("invalid email format");
        }
        value = satinized;
    }
}
