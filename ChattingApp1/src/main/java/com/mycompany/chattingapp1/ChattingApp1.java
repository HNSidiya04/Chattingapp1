/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chattingapp1;

import java.util.Scanner;

public class ChattingApp1 {

    static LoginTest registeredUser = null;
    static boolean loggedIn = false;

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
            input.nextLine();

            switch (choice) {
                case 1:
                    register(input);
                    break;
                case 2:
                    if (login(input)) {
                        ChattingApp1Menu(input);
                    }
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 3);

        input.close();
    }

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

        LoginTest user = new LoginTest(firstName, lastName, username, password, phone);

        if (user.checkUserName()) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username "
                    + "contains an underscore and is no more than five characters in length.");
        }

        if (user.checkPasswordComplexity()) {
            System.out.println("Password successfully captured.");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password "
                    + "contains at least eight characters, a capital letter, a number, and a special character.");
        }

        if (user.checkCellPhoneNumber()) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }

        System.out.println(user.registerUser());

        if (user.checkUserName() && user.checkPasswordComplexity() && user.checkCellPhoneNumber()) {
            registeredUser = user;
        }
    }

    public static boolean login(Scanner input) {
        System.out.println("\n--- Login ---");

        if (registeredUser == null) {
            System.out.println("No registered user found. Please register first.");
            return false;
        }

        System.out.print("Enter Username: ");
        String loginUser = input.nextLine();

        System.out.print("Enter Password: ");
        String loginPass = input.nextLine();

        String status = registeredUser.returnLoginStatus(loginUser, loginPass);
        System.out.println(status);

        loggedIn = registeredUser.loginUser(loginUser, loginPass);
        return loggedIn;
    }

    public static void ChattingApp1Menu(Scanner input) {
        System.out.println("\nWelcome to ChattingApp, "
                + registeredUser.getFirstName() + " " + registeredUser.getLastName() + ".");

        // FIX: wrapped parseInt in try-catch to prevent crash on bad input
        int numMessages = 0;
        while (numMessages <= 0) {
            System.out.print("How many messages do you wish to send? ");
            try {
                numMessages = Integer.parseInt(input.nextLine().trim());
                if (numMessages <= 0) System.out.println("Please enter a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        boolean running = true;

        while (running) {
            System.out.println("\n1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    sendMessages(input, numMessages);
                    break;
                case "2":
                    System.out.println(Message.printMessages());
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }

        System.out.println("\n--- All Sent Messages ---");
        System.out.println(Message.printMessages());
        // FIX: updated method name — was returnTotalMessagess() (double s)
        System.out.println("Total messages sent: " + Message.returnTotalMessages());
    }

    private static void sendMessages(Scanner input, int numMessages) {
        int sent = 0;

        while (sent < numMessages) {
            System.out.print("Enter recipient number (with international code, e.g. +27...): ");
            String recipient = input.nextLine().trim();

            System.out.print("Enter message (max 250 characters): ");
            String messageText = input.nextLine().trim();

            if (messageText.length() > 250) {
                int excess = messageText.length() - 250;
                System.out.println("Message exceeds 250 characters by " + excess + "; please reduce the size.");
                continue;
            }

            Message msg = new Message(recipient, messageText);

            String recipientCheck = msg.checkRecipientCell();
            System.out.println(recipientCheck);
            if (!recipientCheck.contains("successfully")) continue;

            System.out.println("Message Hash: " + msg.getMessageHash());

            System.out.println("\n1) Send Message\n2) Disregard Message\n3) Store Message");
            System.out.print("Choose: ");

            // FIX: wrapped parseInt in try-catch
            int action = 0;
            try {
                action = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }

            System.out.println(msg.SentMessage(action));

            // FIX: increment sent for both Send (1) and Store (3) so loop can terminate
            if (action == 1 || action == 3) sent++;
        }
    }
}