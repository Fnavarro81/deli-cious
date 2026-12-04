package com.pluralsight.ui;

import com.pluralsight.data.ReceiptWriter;
import com.pluralsight.model.*;
import com.pluralsight.model.toppings.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class UserInterface {
    private final Scanner inputScanner = new Scanner(System.in);

    private static final String[] SANDWICH_SIZES = {"4", "8", "12"};
    private static final String[] BREAD_OPTIONS = {"white", "wheat", "rye", "wrap"};
    private static final String[] DRINK_SIZES = {"Small", "Medium", "Large"};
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
            System.out.println("0) Exit");
            System.out.print("Select an option: ");
            String choice = inputScanner.nextLine().trim();

            if (choice.equals("1")) {
                runOrderScreen(new Order());
            } else if (choice.equals("0")) {
                System.out.println("Goodbye!");
                return;
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void runOrderScreen(Order order) {
        while (true) {
            System.out.println("\n===== Order Screen =====");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Please select an option: ");
            String choice = inputScanner.nextLine().trim();

            if (choice.equals("1")) {
                addSandwich(order);
            } else if (choice.equals("2")) {
                addDrink(order);
            } else if (choice.equals("3")) {
                addChips(order);
            } else if (choice.equals("4")) {
                if (!order.isValidForCheckout()) {
                    System.out.println("Order must have at least 1 sandwich, drink, or chips to checkout.");
                } else {
                    checkout(order);
                    return;
                }
            } else if (choice.equals("0")) {
                System.out.println("Order cancelled.");
                return;
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void addSandwich(Order order) {
        System.out.println("\n===== Add Sandwich =====");
        String size;
        while (true) {
            System.out.print("Select size (4, 8, or 12): ");
            size = inputScanner.nextLine().trim();
            if (size.equals("4") || size.equals("8") || size.equals("12")) {
                break;
            }
            System.out.println("Invalid option. Please try again.");
        }
        String bread = promptOption("Select bread (white, wheat, rye, wrap): ", BREAD_OPTIONS);
        boolean toasted = promptYesNo("Would you like the sandwich toasted? (y/n): ");

        Sandwich sandwich = new Sandwich(size, bread, toasted);

        while (true) {
            printOptions("Available Meats", MEAT_OPTIONS);
            System.out.print("Enter a meat name or number (or press Enter when done): ");
            String input = inputScanner.nextLine().trim();
            if (input.isEmpty()) {
                break;
            }
            String meatName = resolveOption(input, MEAT_OPTIONS);
            if (meatName == null) {
                System.out.println("Invalid meat option. Please try again.");
                continue;
            }
            boolean extra = promptYesNo("Extra meat? (y/n): ");
            MeatTopping meat = new MeatTopping(meatName, extra);
            sandwich.addTopping(meat);
            System.out.println("Added: " + meat.formatDetails(size));
        }

        while (true) {
            printOptions("Available Cheeses", CHEESE_OPTIONS);
            System.out.print("Enter a cheese name or number (or press Enter when done): ");
            String input = inputScanner.nextLine().trim();
            if (input.isEmpty()) {
                break;
            }
            String cheeseName = resolveOption(input, CHEESE_OPTIONS);
            if (cheeseName == null) {
                System.out.println("Invalid cheese option. Please try again.");
                continue;
            }
            boolean extra = promptYesNo("Extra cheese? (y/n): ");
            CheeseTopping cheese = new CheeseTopping(cheeseName, extra);
            sandwich.addTopping(cheese);
            System.out.println("Added: " + cheese.formatDetails(size));
        }

        while (true) {
            printOptions("Available Regular Toppings", REGULAR_TOPPING_OPTIONS);
            System.out.print("Enter a regular topping name or number (or press Enter when done): ");
            String input = inputScanner.nextLine().trim();
            if (input.isEmpty()) {
                break;
            }
            String regName = resolveOption(input, REGULAR_TOPPING_OPTIONS);
            if (regName == null) {
                System.out.println("Invalid regular topping option. Please try again.");
                continue;
            }
            RegularTopping regTopping = new RegularTopping(regName, false);
            sandwich.addTopping(regTopping);
            System.out.println("Added: " + regTopping.formatDetails(size));
        }

        while (true) {
            printOptions("Available Sauces", SAUCE_OPTIONS);
            System.out.print("Enter a sauce name or number (or press Enter when done): ");
            String input = inputScanner.nextLine().trim();
            if (input.isEmpty()) {
                break;
            }
            String sauceName = resolveOption(input, SAUCE_OPTIONS);
            if (sauceName == null) {
                System.out.println("Invalid sauce option. Please try again.");
                continue;
            }
            Sauce sauce = new Sauce(sauceName);
            sandwich.addSauce(sauce);
            System.out.println("Added Sauce: " + sauce.getName() + " (Included)");
        }

        while (true) {
            printOptions("Available Sides", SIDE_OPTIONS);
            System.out.print("Enter a side name or number (or press Enter when done): ");
            String input = inputScanner.nextLine().trim();
            if (input.isEmpty()) {
                break;
            }
            String sideName = resolveOption(input, SIDE_OPTIONS);
            if (sideName == null) {
                System.out.println("Invalid side option. Please try again.");
                continue;
            }
            Side side = new Side(sideName);
            sandwich.addSide(side);
            System.out.println("Added Side: " + side.getName() + " (Included)");
        }

        order.addItem(sandwich);
        System.out.println("\nThank you! Your sandwich is complete:");
        System.out.println(sandwich.formatReceiptLine());
    }

    private void addDrink(Order order) {
        System.out.println("\n===== Add Drink =====");
        String size = promptOption("Select size (Small, Medium, Large): ", DRINK_SIZES);

        String flavor;
        while (true) {
            System.out.print("Enter drink flavor: ");
            flavor = inputScanner.nextLine().trim();
            if (!flavor.isEmpty()) {
                break;
            }
            System.out.println("Drink flavor cannot be empty. Please try again.");
        }

        Drink drink = new Drink(size, flavor);
        order.addItem(drink);
        System.out.println("Added: " + drink.getName());
    }

    private void addChips(Order order) {
        System.out.println("\n===== Add Chips =====");
        String flavor;
        while (true) {
            System.out.print("Enter chips flavor: ");
            flavor = inputScanner.nextLine().trim();
            if (!flavor.isEmpty()) {
                break;
            }
            System.out.println("Chips flavor cannot be empty. Please try again.");
        }

        Chips chips = new Chips(flavor);
        order.addItem(chips);
        System.out.println("Added: " + chips.getName());
    }

    private void checkout(Order order) {
        System.out.println("\n===== Checkout =====");
        for (OrderItem item : order.getItems()) {
            System.out.println(item.formatReceiptLine());
        }
        BigDecimal total = order.getTotal().setScale(2, RoundingMode.HALF_UP);
        System.out.println("------------------------------------------");
        System.out.println(String.format("%-32s $%6s", "TOTAL", total.toPlainString()));

        while (true) {
            System.out.println("\nC) Confirm Order");
            System.out.println("X) Cancel Order");
            System.out.print("Choose an option: ");
            String choice = inputScanner.nextLine().trim();

            if (choice.equalsIgnoreCase("C")) {
                try {
                    ReceiptWriter receiptWriter = new ReceiptWriter();
                    String savedPath = receiptWriter.saveReceipt(order);
                    System.out.println("Order confirmed! Receipt saved to: " + savedPath);
                } catch (IOException e) {
                    System.out.println("Failed to save receipt: " + e.getMessage());
                }
                return;
            } else if (choice.equalsIgnoreCase("X")) {
                System.out.println("Order cancelled. Returning to Home Screen.");
                return;
            } else {
                System.out.println("Invalid option. Enter C to confirm or X to cancel.");
            }
        }
    }

    private void printOptions(String title, String[] options) {
        System.out.println("\n" + title + ":");
        for (int index = 0; index < options.length; index++) {
            System.out.println("  " + (index + 1) + ") " + options[index]);
        }
    }

    private String promptOption(String prompt, String[] options) {
        while (true) {
            System.out.print(prompt);
            String input = inputScanner.nextLine().trim();
            String resolved = resolveOption(input, options);
            if (resolved != null) {
                return resolved;
            }
            System.out.println("Invalid option. Please try again.");
        }
    }

    private boolean promptYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = inputScanner.nextLine().trim();
            if (input.equalsIgnoreCase("y")) {
                return true;
            } else if (input.equalsIgnoreCase("n")) {
                return false;
            } else {
                System.out.println("Invalid option. Please enter y or n.");
            }
        }
    }

    private String resolveOption(String input, String[] options) {
        try {
            int index = Integer.parseInt(input) - 1;
            if (index >= 0 && index < options.length) {
                return options[index];
            }
        } catch (NumberFormatException ignored) {
        }

        for (String option : options) {
            if (option.equalsIgnoreCase(input)) {
                return option;
            }
        }

        return null;
    }
}
