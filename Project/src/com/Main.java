package com;
import java.util.Scanner;

public class Main {


	
	    // Hardcoded login credentials
	    static String USERNAME = "admin";
	    static String PASSWORD = "1234";

	    // Simple Bank balance
	    static double balance = 5000.0;

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("===== BANK LOGIN SYSTEM =====");

	        int attempts = 0;
	        boolean loggedIn = false;

	        // Login attempt loop
	        while (attempts < 3) {
	            System.out.print("Enter Username: ");
	            String user = sc.nextLine();

	            System.out.print("Enter Password: ");
	            String pass = sc.nextLine();

	            if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
	                loggedIn = true;
	                break;
	            } else {
	                attempts++;
	                System.out.println("Invalid Credentials! Attempts left: " + (3 - attempts));
	            }
	        }

	        if (!loggedIn) {
	            System.out.println("Too many failed attempts. Account locked!");
	            System.exit(0);
	        }

	        // After successful login
	        System.out.println("\nLogin Successful! Welcome to your Bank Account.\n");

	        while (true) {
	            System.out.println("===== BANK MENU =====");
	            System.out.println("1. Check Balance");
	            System.out.println("2. Deposit Amount");
	            System.out.println("3. Withdraw Amount");
	            System.out.println("4. Exit");
	            System.out.print("Enter choice: ");

	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.println("Your Balance: ₹" + balance);
	                    break;

	                case 2:
	                    System.out.print("Enter deposit amount: ");
	                    double dep = sc.nextDouble();
	                    balance += dep;
	                    System.out.println("Amount Deposited! New Balance: ₹" + balance);
	                    break;

	                case 3:
	                    System.out.print("Enter withdrawal amount: ");
	                    double wd = sc.nextDouble();

	                    if (wd > balance) {
	                        System.out.println("Insufficient Balance!");
	                    } else {
	                        balance -= wd;
	                        System.out.println("Withdrawal Successful! New Balance: ₹" + balance);
	                    }
	                    break;

	                case 4:
	                    System.out.println("Thank you for banking with us!");
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid choice! Try again.");
	            }

	            System.out.println(); // blank line
	        }
	    }
	}



