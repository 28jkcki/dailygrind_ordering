import java.util.Scanner;

public class OrderingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        MenuItem[] menu = {
            new Drink("D01", "Milk Tea", 110.00, 15),
            new Drink("D02", "Spanish Latte", 120.00, 12),
            new Drink("D03", "Mocha Frappe", 135.00, 10),
            new Drink("D04", "Caramel Macchiato", 125.00, 8),
            new Pastry("P01", "Cinnamon Roll", 85.00, 10),
            new Pastry("P02", "Blueberry Muffin", 70.00, 8),
            new Pastry("P03", "Butter Croissant", 60.00, 6),
            new Pastry("P04", "Smores Cookie", 45.00, 2)
        };

        System.out.println("<3 Good days start with great coffee.");
        System.out.println("Welcome to The Daily Grind! =^w^= :3 ");

        do {
            System.out.println("\nThe Daily Grind Stall !!");
            System.out.println("[1] <3 View Menu");
            System.out.println("[2] <3 Place an Order");
            System.out.println("[0] <3 Exit");
            choice = readInt(sc, "Choose an Option: ");

            switch (choice) {
                case 1 -> viewMenu(menu);
                case 2 -> placeOrder(menu, sc);
                case 0 -> System.out.println("Thank you so much !! I hope you enjoyed your experience at The Daily Grind. <3");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }


    static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Oops! Numbers only please. <3");
            }
        }
    }

    static void viewMenu(MenuItem[] menu) {
        System.out.println("\nTHE DAILY GRIND MENU =^w^=");
        for (MenuItem item : menu) {
            item.displayInfo();
        }
    }

    static int findItem(MenuItem[] menu, String code) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].getCode().equalsIgnoreCase(code)) {
                return i;
            }
        }
        return -1;
    }

    static void placeOrder(MenuItem[] menu, Scanner sc) {
        int[] ordered = new int[menu.length];
        double subtotal = 0;

        viewMenu(menu);

        while (true) {
            System.out.print("\nWhat would you like to order today? <3 (Enter item code, or X if you're done!): ");
            String code = sc.nextLine().trim();

            if (code.equalsIgnoreCase("X")) {
                break;
            }

            int index = findItem(menu, code);
            if (index == -1) {
                System.out.println("Oops! We can't find that item :( Please try again! <3");
                continue;
            }

            int qty = readInt(sc, "How many would you like? :DD ");

            if (qty <= 0) {
                System.out.println("Oops! Quantity must be at least 1.");
            } else if (qty > menu[index].getStock()) {
                System.out.println("Awww, Sorry! Not enough stock. Only " + menu[index].getStock() + " left.");
            } else {
                menu[index].reduceStock(qty);
                ordered[index] += qty;
                subtotal += menu[index].computePrice(qty);
                System.out.println("Yay! Added: " + qty + " x " + menu[index].getName());
            }
        }

        if (subtotal == 0) {
            System.out.println("No items ordered. Come back soon! <3");
            return;
        }

        printReceipt(menu, ordered, subtotal);
    }

    static void printReceipt(MenuItem[] menu, int[] ordered, double subtotal) {
        Discountable discount = new BulkDiscount();
        double discountAmt = discount.applyDiscount(subtotal);
        double total = subtotal - discountAmt;

        System.out.println("\n============== RECEIPT ==============");
        System.out.println("        The Daily Grind Stall");
        System.out.println("-------------------------------------");
        for (int i = 0; i < menu.length; i++) {
            if (ordered[i] > 0) {
                System.out.printf("%-18s %2d x %6.2f = %8.2f%n",
                        menu[i].getName(), ordered[i], menu[i].getPrice(),
                        menu[i].computePrice(ordered[i]));
            }
        }
        System.out.println("-------------------------------------");
        System.out.printf("Subtotal:  PHP %9.2f%n", subtotal);
        System.out.printf("Discount:  PHP %9.2f%n", discountAmt);
        System.out.printf("TOTAL:     PHP %9.2f%n", total);
        System.out.println("=====================================");
    }
}
