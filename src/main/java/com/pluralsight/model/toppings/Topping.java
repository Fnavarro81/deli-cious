package com.pluralsight.model.toppings;

import java.math.BigDecimal;

public abstract class Topping {
    private final String name;
    private final boolean extra;

    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    public abstract BigDecimal getPrice(String size);

    public String formatDetails(String size) {
        BigDecimal price = getPrice(size);
        String extraTag = extra ? " [Extra]" : "";
        String priceTag = price.compareTo(BigDecimal.ZERO) > 0 ? String.format(" (+$%.2f)", price) : " (Included)";
        return name + extraTag + priceTag;
    }
}
