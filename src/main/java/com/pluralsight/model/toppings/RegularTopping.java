package com.pluralsight.model.toppings;

import java.math.BigDecimal;

public class RegularTopping extends Topping{
    public RegularTopping(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size) {
        return BigDecimal.ZERO;
    }

}
