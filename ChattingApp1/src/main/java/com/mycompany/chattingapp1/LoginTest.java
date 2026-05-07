/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chattingapp1;

public class LoginTest {

    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;

    // Constructor
    public LoginTest(String firstName, String lastName, String username, String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    // ── Validation methods ──────────────────────────────────────────────────────

    /**
     * Username must contain an underscore and be no more than 5 characters long.
     */
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    /**
     * Password must be at least 8 characters, contain a capital letter,
     * a number, and a special character.
     */
    public boolean checkPasswordComplexity() {
        boolean length  = password.length() >= 8;
        boolean capital = password.matches(".*[A-Z].*");
        boolean number  = password.matches(".*[0-9].*");
        boolean special = password.matches(".*[^a-zA-Z0-9].*");
        return length && capital && number && special;
    }

    /**
     * Cell phone must start with +27 followed by exactly 9 digits.
     * Reference: regular expression pattern for South African numbers.
     */
    public boolean checkCellPhoneNumber() {
        return cellPhoneNumber.matches("^\\+27\\d{9}$");
    }

    // ── Registration ────────────────────────────────────────────────────────────

    /**
     * Returns a registration status message based on validation results.
     */
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your username "
                 + "contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password "
                 + "contains at least eight characters, a capital letter, a number, and a special character.";
        }
        return firstName + ", " + lastName + " it is great to see you.";
    }

    // ── Login ───────────────────────────────────────────────────────────────────

    /**
     * Verifies that the supplied credentials match the stored ones.
     */
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return username.equals(enteredUsername) && password.equals(enteredPassword);
    }

    /**
     * Returns the appropriate login status message.
     */
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // ── Getters (used by ChattingApp) ────────────────────────────────────────────

    public String getFirstName()        { return firstName; }
    public String getLastName()         { return lastName; }
    public String getUsername()         { return username; }
    public String getCellPhoneNumber()  { return cellPhoneNumber; }
}