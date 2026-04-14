/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chattingapp1;

/**
 *
 * @author Student
 */
import java.util.Scanner;
public class ChattingApp1 {

    // Stores the registered user between register() and login()
    static LoginTest registeredUser = null;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    register(input);
                    break;
                case 2:
                    login(input);
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 3); // Exit only on option 3

        input.close();
    }

    // ── Register ────────────────────────────────────────────────────────────────

    public static void register(Scanner input) {
        System.out.println("\n--- Registration ---");

        System.out.print("Enter First Name: ");
        String firstName = input.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        System.out.print("Enter SA Cell Phone (+27...): ");
        String phone = input.nextLine();

        // Build a Login object to use its validation methods
        LoginTest user = new LoginTest(firstName, lastName, username, password, phone);

        // Username feedback
        if (user.checkUserName()) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username "
                    + "contains an underscore and is no more than five characters in length.");
        }

        // Password feedback
        if (user.checkPasswordComplexity()) {
            System.out.println("Password successfully captured.");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password "
                    + "contains at least eight characters, a capital letter, a number, and a special character.");
        }

        // Cell phone feedback
        if (user.checkCellPhoneNumber()) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }

        // Registration result via registerUser()
        System.out.println(user.registerUser());

        // Only store user if all fields are valid
        if (user.checkUserName() && user.checkPasswordComplexity() && user.checkCellPhoneNumber()) {
            registeredUser = user;
        }
    }

    // ── Login ────────────────────────────────────────────────────────────────────

    public static void login(Scanner input) {
        System.out.println("\n--- Login ---");

        if (registeredUser == null) {
            System.out.println("No registered user found. Please register first.");
            return;
        }

        System.out.print("Enter Username: ");
        String loginUser = input.nextLine();

        System.out.print("Enter Password: ");
        String loginPass = input.nextLine();

        System.out.println(registeredUser.returnLoginStatus(loginUser, loginPass));
    }
}

