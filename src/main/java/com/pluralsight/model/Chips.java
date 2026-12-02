package com.pluralsight.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Chips implements OrderItem{
    private final String flavor;

    public Chips(String flavor) {
        this.flavor = flavor;
    }

    @Override
    public String getName() {
        return "Chips (" + flavor + ")";
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.valueOf(1.50);
    }

    @Override
    public String formatReceiptLine() {
        BigDecimal formatedPrice = getPrice().setScale(2, RoundingMode.HALF_UP);
        return String.format("%-32s $%6s", getName(), formatedPrice.toPlainString());
    }
}
