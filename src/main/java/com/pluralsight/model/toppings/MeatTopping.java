package com.pluralsight.model.toppings;

import java.math.BigDecimal;

public class MeatTopping extends PremiumTopping{
    public MeatTopping(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal base;
        if ("4".equals(size)) {
            base = BigDecimal.valueOf(1.00);
        } else if ("8".equals(size)) {
            base = BigDecimal.valueOf(2.00);
        } else if ("12".equals(size)) {
            base = BigDecimal.valueOf(3.00);
        } else {
            throw new IllegalArgumentException("Unknown sandwich size: " + size);
        }

        if (!isExtra()) {
            return base;
        }

        BigDecimal extraCost;
        if ("4".equals(size)) {
            extraCost = BigDecimal.valueOf(0.50);
        } else if ("8".equals(size)) {
            extraCost = BigDecimal.valueOf(1.00);
        } else {
            extraCost = BigDecimal.valueOf(1.50);
        }

        return base.add(extraCost);
    }
}
