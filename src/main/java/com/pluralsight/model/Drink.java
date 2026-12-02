package com.pluralsight.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Drink implements OrderItem{
    private final String size;
    private final String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public String getName() {
        return size + " Drink (" + flavor + ")";
    }

    @Override
    public BigDecimal getPrice() {
        if (size.equalsIgnoreCase("small")) {
            return BigDecimal.valueOf(2.00);
        } else if (size.equalsIgnoreCase("medium")) {
            return BigDecimal.valueOf(2.50);
        } else if (size.equalsIgnoreCase("large")) {
            return BigDecimal.valueOf(3.00);
        } else {
            throw new IllegalArgumentException("Unknown drink size: " + size);
        }
    }

    @Override
    public String formatReceiptLine() {
        BigDecimal formattedPrice = getPrice().setScale(2, RoundingMode.HALF_UP);
        return String.format("%-32s $%6s", getName(), formattedPrice.toPlainString());
    }
}
