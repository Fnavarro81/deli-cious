package com.pluralsight.model.toppings;

import java.math.BigDecimal;

public class Sauce {
    private final String name;

    public Sauce(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }
}
