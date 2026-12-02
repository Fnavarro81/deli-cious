package com.pluralsight.model;

import com.pluralsight.model.toppings.Sauce;
import com.pluralsight.model.toppings.Side;
import com.pluralsight.model.toppings.Topping;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Sandwich implements OrderItem {
    private final String size;
    private final String bread;
    private boolean toasted;
    private final List<Topping> toppings;
    private final List<Sauce> sauces;
    private final List<Side> sides;

    public Sandwich(String size, String bread, boolean toasted) {
        this.size = size;
        this.bread = bread;
        this.toasted = toasted;
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void addSauce(Sauce sauce) {
        sauces.add(sauce);
    }

    public void addSide(Side side) {
        sides.add(side);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal total;
        if (size.equals("4")) {
            total = BigDecimal.valueOf(5.50);
        } else if (size.equals("8")) {
            total = BigDecimal.valueOf(7.00);
        } else if (size.equals("12")) {
            total = BigDecimal.valueOf(8.50);
        } else {
            throw new IllegalArgumentException("Unknown sandwich size: " + size);
        }

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }
        return total;
    }

    @Override
    public String getName() {
        String toastedText;
        if (toasted) {
            toastedText = " (Toasted)";
        } else {
            toastedText = "";
        }
        return size + "\" " + bread + " Sandwich" + toastedText;
    }

    @Override
    public String formatReceiptLine() {
        StringBuilder stringBuilder = new StringBuilder();
        BigDecimal formattedPrice = getPrice().setScale(2, RoundingMode.HALF_UP);
        stringBuilder.append(String.format("%-32s $%6s%n", getName(), formattedPrice.toPlainString()));
        for (Topping topping : toppings) {
            stringBuilder.append("  + ").append(topping.formatDetails(size)).append("\n");
        }
        for (Sauce s : sauces) {
            stringBuilder.append("  + Sauce: ").append(s.getName()).append(" (Included)\n");
        }
        for (Side side : sides) {
            stringBuilder.append("  + Side: ").append(side.getName()).append(" (Included)\n");
        }
        return stringBuilder.toString().trim();
    }
}

