package com.pluralsight.model;

import java.math.BigDecimal;

public interface OrderItem {
    String getName();
    BigDecimal getPrice();
    String formatReceiptLine();
}
