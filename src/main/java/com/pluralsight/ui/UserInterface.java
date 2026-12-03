package com.pluralsight.ui;

import com.pluralsight.model.Order;
import com.pluralsight.model.Sandwich;

import java.util.Scanner;

public class UserInterface {
    Scanner inputScanner = new Scanner(System.in);
    private static final String[] MEAT_OPTIONS = {
            "Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon"
    };
    private static final String[] CHEESE_OPTIONS = {
            "American", "Provolone", "Cheddar", "Swiss"
    };
    private static final String[] REGULAR_TOPPING_OPTIONS = {
            "Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapenos",
            "Cucumbers", "Pickles", "Guacamole", "Mushrooms"
    };
    private static final String[] SAUCE_OPTIONS = {
            "Mayo", "Mustard", "Ketchup", "Ranch", "Thousand Islands", "Vinaigrette"
    };
    private static final String[] SIDE_OPTIONS = {
            "Au Jus", "Sauces"
    };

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
        System.out.println("\n===== Add Sandwich =====");
        System.out.println("Select Size (4, 8, or 12): ");
        String size = inputScanner.nextLine().trim();

        System.out.println("Select bread (white, wheat, rye, wrap): ");
        String bread = inputScanner.nextLine().trim();

        System.out.println("Would you like the sandwich toasted? (y/n): ");
        boolean toasted = inputScanner.nextLine().trim().equalsIgnoreCase("y");

        Sandwich sandwich = new Sandwich(size, bread, toasted);

        while (true) {
            printOption("Available Meats", MEAT_OPTIONS);
            System.out.println("Enter a meat name or number (or press Enter when done: ");
            String input = inputScanner.nextLine().trim();
            if (input.isEmpty()) {
                break;
            }
        }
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

    private void printOption(String title, String[] options) {
        System.out.println("\n" + title + ":");
        for (int index = 0; index < options.length; index++) {
            System.out.println(" " + (index + 1) + ") " + options[1]);
        }
    }
}
