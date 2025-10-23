package jobsheet7;

import java.util.Scanner;

public class Tugas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
        int price = 50_000;
        int ticketCount = 0, totalPrice = 0, ticketBought = 0;


        do {
            System.out.println("=== Ticket Purchase ===");
            System.out.println("Price per ticket: " + price);
            System.out.println("Enter number of tickets to purchase (minimum 1): ");
            ticketBought = input.nextInt();

            if (ticketBought > 0) {
                ticketCount += ticketBought;
                int subtotalPrice = ticketCount * price;
                System.out.println("Total tickets purchased: " + ticketCount);
                System.out.println("Total price: " + totalPrice);
            } else {
                System.out.println("Please enter a valid number of tickets (minimum 1).");
            }
        } while (ticketCount <= 0);
    }
}
