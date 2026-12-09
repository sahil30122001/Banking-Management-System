package com.hk1;
import java.util.Scanner;

public class BankingProgram {

    static Scanner sc = new Scanner(System.in);

    static String name;
    static int accountNumber = 100001;
    static double balance;

    // Create Account
    static void createAccount() {

        System.out.print("Enter your name: ");
        name = sc.nextLine();

        accountNumber++;

        System.out.print("Enter initial deposit: ");
        balance = sc.nextDouble();

        System.out.println("Account created successfully!");
        System.out.println("Account Number: " + accountNumber);
    }

    // Deposit
    static void deposit() {

        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful!");
            System.out.println("Balance: ₹" + balance);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Withdraw
    static void withdraw() {

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdraw successful!");
            System.out.println("Balance: ₹" + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Check Balance
    static void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    // Account Details
    static void accountDetails() {
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₹" + balance);
    }

    public static void main(String[] args) {

        createAccount();

        int choice;

        do {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Details");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    deposit();
                    break;

                case 2:
                    withdraw();
                    break;

                case 3:
                    checkBalance();
                    break;

                case 4:
                    accountDetails();
                    break;

                case 5:
                    System.out.println("Thank you for banking with us!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}