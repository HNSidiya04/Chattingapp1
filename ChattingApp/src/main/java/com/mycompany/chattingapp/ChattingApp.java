
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chattingapp;

/**
 *
 * @author Student
 */
import java.util.Scanner;
import java.io.*;
public class ChattingApp {
    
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

    
    }
}
    

   
