/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.mycompany.chattingapp1.LoginTest;
/**
 *
 * @author Student
 */
public class Logintst {

    

    @Test
    public void testUsernameCorrect_returnsWelcomeMessage() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Kyle, Smith it is great to see you.", login.registerUser());
    }

    @Test
    public void testUsernameIncorrect_returnsErrorMessage() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Username is not correctly formatted; please ensure that your username "
                + "contains an underscore and is no more than five characters in length.",
                login.registerUser());
    }

    @Test
    public void testPasswordCorrect_returnsWelcomeMessage() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Kyle, Smith it is great to see you.", login.registerUser());
    }

    @Test
    public void testPasswordIncorrect_returnsErrorMessage() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "password", "+27838968976");
        assertEquals("Password is not correctly formatted; please ensure that the password "
                + "contains at least eight characters, a capital letter, a number, and a special character.",
                login.registerUser());
    }

    // ── assertTrue / assertFalse TESTS ──────────────────────────────────────────

    @Test
    public void testCellPhoneCorrect_returnsTrue() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testCellPhoneIncorrect_returnsFalse() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "08966553");
        assertFalse(login.checkCellPhoneNumber());
    }

    @Test
    public void testLoginSuccessful_returnsTrue() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginFailed_returnsFalse() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(login.loginUser("wrongUser", "wrongPass"));
    }

    @Test
    public void testUsernameCorrect_returnsTrue() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.checkUserName());
    }

    @Test
    public void testUsernameIncorrect_returnsFalse() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(login.checkUserName());
    }

    @Test
    public void testPasswordMeetsComplexity_returnsTrue() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordDoesNotMeetComplexity_returnsFalse() {
        com.mycompany.chattingapp1.LoginTest login = new com.mycompany.chattingapp1.LoginTest("Kyle", "Smith", "kyl_1", "password", "+27838968976");
        assertFalse(login.checkPasswordComplexity());
    }
}

    
    

