package com.pluralsight.model.toppings;

import java.math.BigDecimal;

public class Side {
    private final String name;

    public Side(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }
}
