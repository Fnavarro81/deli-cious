# DELI-cious — Custom Sandwich Shop POS
A POS application that builds custom orders that include either sandwiches, drinks, or chips and then saves a receipt for the order.
## Features
- Main menu lets you begin your order or exit the program
- Build a sandwich with your choice of size, bread, whether it's toasted, meats, cheeses, toppings, sauces, and sides.
- Selection of drinks that range in sizes from small, medium, or large as well as a chips selection.
- A checkout allows you to see your cart with the current price before confirming.
- Orders that are completed are saved as .txt in the receipts folder.
## Project structure
└── src/main/java/com/pluralsight/
├── App.java                      # Application entry point
├── data/
│   └── ReceiptWriter.java        # Formats and writes order receipts to disk
├── model/
│   ├── Chips.java                # Chips order item
│   ├── Drink.java                # Drink order item
│   ├── Order.java                # Manages order items and total calculation
│   ├── OrderItem.java            # Interface for all purchasable order items
│   ├── Sandwich.java             # Custom sandwich model with toppings, sauces, and sides
│   └── toppings/
│       ├── CheeseTopping.java    # Premium cheese topping pricing
│       ├── MeatTopping.java      # Premium meat topping pricing
│       ├── PremiumTopping.java   # Abstract base class for paid toppings
│       ├── RegularTopping.java   # Included regular toppings
│       ├── Sauce.java            # Included sandwich sauces
│       ├── Side.java             # Included sandwich sides
│       └── Topping.java          # Abstract base class for sandwich toppings
└── ui/
└── UserInterface.java        # Console menus, prompts, and input validation
