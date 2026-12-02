package com.pluralsight.model.toppings;

import java.math.BigDecimal;

public class CheeseTopping extends PremiumTopping{
    public CheeseTopping(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal base;
        if (size.equals("4")) {
            base = BigDecimal.valueOf(0.75);
        } else if (size.equals("8")) {
            base = BigDecimal.valueOf(1.50);
        } else if (size.equals("12")) {
            base = BigDecimal.valueOf(2.25);
        } else {
            throw new IllegalArgumentException("Unknown sandwich size: " + size);
        }

        if (!isExtra()) {
            return base;
        }

        BigDecimal extraCost;
        if (size.equals("4")) {
            extraCost = BigDecimal.valueOf(0.30);
        } else if (size.equals("8")) {
            extraCost = BigDecimal.valueOf(0.60);
        } else {
            extraCost = BigDecimal.valueOf(0.90);
        }

        return base.add(extraCost);
    }
}
