package com.pluralsight.ui;

import com.pluralsight.model.Order;

import java.util.Scanner;

public class UserInterface {
    Scanner inputScanner = new Scanner(System.in);

    public void runHomeScreen() {
        while (true) {
            System.out.println("\n===== HomeScreen =====");
            System.out.println("1) New Order");
            System.out.println("0) #Exit");
            System.out.println("Select an option: ");
            String choice = inputScanner.nextLine().trim();

            if (choice.equals("1")) {
                runOrderScreen(new Order());
            } else if (choice.equals("0")) {
                System.out.println("Goodbye!");
                return;
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    private void runOrderScreen(Order order) {
        System.out.println("\n===== Order Screen =====");

        System.out.println("1) Add Sandwich");
        System.out.println("2) Add Drink");
        System.out.println("3) Add Chips");
        System.out.println("4) Checkout");
        System.out.println("0) Cancel Order");
        System.out.println("Please select an option: ");
        String choice = inputScanner.nextLine().trim();

        if (choice.equals("1")) {
            addSandwich(order);
        } else if (choice.equals("2")) {
            addDrink(order);
        } else if (choice.equals("3")) {
            addChips(order);
        } else if (choice.equals("4")) {
            if (!order.isValidForCheckout()) {
                System.out.println("Order must have at least 1 sandwich, drink, or chips to checkout");
            } else {
                checkout(order);
            }
        } else if (choice.equals("0")) {
            System.out.println("Order cancelled");
            return;
        } else {
            System.out.println("Invalid option");
        }
    }

    private void addSandwich(Order order) {
        return;
    }

    private void addDrink(Order order) {
        return;
    }

    private void addChips(Order order) {
        return;
    }

    private void checkout(Order order) {
        return;
    }
}
