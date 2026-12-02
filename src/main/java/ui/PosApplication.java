package ui;

import java.util.Scanner;

public class PosApplication {
    public void runHomeScreen() {
        Scanner inputscanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== HomeScreen =====");
            System.out.println("1) New Order");
            System.out.println("0) #Exit");
            System.out.println("Select an option: ");
            String choice = inputscanner.nextLine().trim();

            if (choice.equals("1")) {
                //runOrderScreen()
                System.out.println("Order");
            } else if (choice.equals("0")) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid option.");
            }
        }
    }
}
