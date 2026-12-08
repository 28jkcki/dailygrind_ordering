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
        
        System.out.println("Welcome to The Daily Grind! :DD ");


        do {
            System.out.println("\nThe Daily Grind Stall !!");
            System.out.println("[1] <3 View Menu");
            System.out.println("[2] <3 Place an Order");
            System.out.println("[0] <3 Exit");
            System.out.print("Choose an Option: ");
            choice = sc.nextInt();


            switch (choice) {
                case 1 -> viewMenu(menu);
                case 2 -> System.out.println("(Order here)");
                case 0 -> System.out.println("Thank you so much !! I hope you enjoyed your experience at The Daily Grind. <3");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }


    static void viewMenu(MenuItem[] menu) {
         System.out.println("\nTHE DAILY GRIND MENU");
        for (MenuItem item : menu) {
            item.displayInfo();
        }
    }
}
