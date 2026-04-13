/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationandlogin;

/**
 *
 * @author Student
 */
import java.util.Scanner;
import java.io.*;
public class RegistrationandLogin {
    
    static String usernames;
    static String passwords;
    static String phone;
    static String firstName;
    static String lastName;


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
               
                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 2);

        input.close();
    }

    // ================= REGISTER =================
    public static void register(Scanner input) {
        System.out.println("\n--- Registration ---");
        
          System.out.print("Enter First Name: ");
        firstName = input.nextLine();
        System.out.print("Enter Last Name: ");
        lastName = input.nextLine();
        System.out.print("Enter Username: ");
        usernames = input.nextLine();
        if (checkUsername(usernames)) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
        }
        System.out.print("Enter Password: ");
        passwords = input.nextLine();
        if (checkPassword(passwords)) {
            System.out.println("Password successfully captured.");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        }
         System.out.print("Enter SA Cell Phone (+27...): ");
        phone = input.nextLine();
        if (checkCellPhoneNumber(phone)) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }

        System.out.println("Registration successful!");
    }

    // ================= LOGIN =================
    public static void login(Scanner input) {
        System.out.println("\n--- Login ---");
        
         System.out.print("Enter Username: ");
        String loginUser = input.nextLine();
        System.out.print("Enter Password: ");
        String loginPass = input.nextLine();
        loginUser(loginUser, loginPass);
    }

    // ================= METHODS =================
    // Username: must contain "_" and be <= 5 characters
    public static boolean checkUsername(String username) {
        return username.contains("_") && username.length() <= 5;
    }
    // Password rules
    public static boolean checkPassword(String password) {
        boolean length = password.length() >= 8;
        boolean capital = password.matches(".*[A-Z].*");
        boolean number = password.matches(".*[0-9].*");
        boolean special = password.matches(".*[^a-zA-Z0-9].*");
        return length && capital && number && special;
    }
    // SA Phone: +27 followed by 9 digits
    public static boolean checkCellPhoneNumber(String phone) {
        return phone.matches("^\\+27\\d{9}$");
    }
    // Login validation
    public static void loginUser(String username, String password) {
        if (username.equals(username) && password.equals(password)) {
            System.out.println("Welcome " + firstName + ", " + lastName + " it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect, please try again.");
        }
    }
}
    

   