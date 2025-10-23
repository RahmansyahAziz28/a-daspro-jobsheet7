package jobsheet7;

import java.util.Scanner;

public class Tugas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
        int price = 50_000;
        int ticketCount = 0, totalPrice = 0, ticketBought = 0;
        boolean nextInput = true;
        do {
            System.out.println("=== Ticket Purchase ===");
            System.out.println("Price per ticket: " + price);
            System.out.print("Enter number of tickets to purchase (minimum 1): ");
            ticketBought = input.nextInt();

            if (ticketBought > 0) {
                ticketCount += ticketBought;
                int subtotalPrice = ticketCount * price;
                System.out.println("Total tickets purchased: " + ticketCount);
                System.out.println("Total price: " + totalPrice);
            } else {
                System.out.println("Please enter a valid number of tickets (minimum 1).");
                continue;
            }

            int discount = 0;
            if (ticketBought > 4) {
                System.out.println("You get a 10% discount for purchasing more than 4 tickets!");
                discount = (int)(ticketCount * price * 0.10);
                totalPrice = (ticketCount * price) - discount;
            } else if(ticketBought > 10) {
                System.out.println("You get a 15% discount for purchasing more than 10 tickets!");
                discount = (int)(ticketCount * price * 0.15);
            } else {
                totalPrice = ticketCount * price;
                totalPrice = (ticketCount * price) - discount;
            }
            System.out.println("Total price: " + totalPrice);
            System.out.print("Do you want to buy more tickets? (yes/no): ");
            String response = input.next();
            if (response.equalsIgnoreCase("no")) {
                nextInput = false;
                System.out.println("Thank you for your purchase!");
            }
        } while (nextInput);
    }
}
