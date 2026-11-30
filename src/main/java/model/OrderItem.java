package model;

public interface OrderItem {
    String getName();
    double getPrice();
    String formatReceiptLine();
}
