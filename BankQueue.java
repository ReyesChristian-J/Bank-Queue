/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication5;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Customer {
    private static int counter = 1;
    private int number;
    private String name;

    public Customer(String name) {
        this.name = name;
        this.number = counter++;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Customer #" + number + " - " + name;
    }
}

public class BankQueue {
    public static void main(String[] args) {
        Queue<Customer> bankQueue = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Bank Queue Menu ---");
            System.out.println("1. Add customer to queue");
            System.out.println("2. Serve next customer");
            System.out.println("3. View queue");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = scanner.nextLine();
                    Customer customer = new Customer(name);
                    bankQueue.add(customer);
                    System.out.println(customer + " added to the queue.");
                    break;
                case 2:
                    if (bankQueue.isEmpty()) {
                        System.out.println("No customers in queue.");
                    } else {
                        Customer served = bankQueue.poll();
                        System.out.println("Serving " + served);
                    }
                    break;
                case 3:
                    if (bankQueue.isEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("Current Queue:");
                        for (Customer c : bankQueue) {
                            System.out.println(c);
                        }
                    }
                    break;
                case 4:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
