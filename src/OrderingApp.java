package src;

import java.util.Scanner;

public class OrderingApp {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to The Daily Grind! :DD ");


        do {
            System.out.println("\nThe Daily Grind Stall !!");
            System.out.println("[1] <3 View Menu");
            System.out.println("[2] <3 Place an Order");
            System.out.println("[0] <3 Exit");
            System.out.print("Choose an Option: ");
            choice = sc.nextInt();


            switch (choice) {
                case 1 -> System.out.println("(Menu here)");
                case 2 -> System.out.println("(Order here)");
                case 0 -> System.out.println("Thank you so much !! I hope you enjoyed your experience at The Daily Grind. <3");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
