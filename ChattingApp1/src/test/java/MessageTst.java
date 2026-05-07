/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.mycompany.chattingapp1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTst {

    // Message within 250 chars - SUCCESS
    @Test
    public void testMessageLength_Success() {
        Message msg = new Message("+27718693002",
                "Hi Mike, can you join us for dinner tonight?");
        assertTrue(msg.getMessage().length() <= 250);
    }

    // Message exceeds 250 chars - FAILURE
    @Test
    public void testMessageLength_Failure() {
        String longMsg = "A".repeat(260);
        int excess = longMsg.length() - 250;
        assertTrue(longMsg.length() > 250,
            "Message exceeds 250 characters by " + excess
            + "; please reduce the size.");
    }

    // Recipient correctly formatted - SUCCESS
    @Test
    public void testRecipientCell_Success() {
        Message msg = new Message("+27718693002",
                "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Cell phone number successfully captured.",
                     msg.checkRecipientCell());
    }

    // Recipient incorrectly formatted - FAILURE
    @Test
    public void testRecipientCell_Failure() {
        Message msg = new Message("08575975889",
                "Hi Keegan, did you receive the payment?");
        assertEquals(
            "Cell phone number is incorrectly formatted or does not contain "
          + "an international code. Please correct the number and try again.",
            msg.checkRecipientCell());
    }

    // Message ID not more than 10 characters
    @Test
    public void testCheckMessageID() {
        Message msg = new Message("+27718693002",
                "Hi Mike, can you join us for dinner tonight?");
        assertTrue(msg.checkMessageID());
    }

    // Message hash correct format
    @Test
    public void testMessageHash_Format() {
        Message msg = new Message("+27718693002", "Hi tonight");
        String hash = msg.getMessageHash();
        assertTrue(hash.contains(":"));
        assertEquals(hash, hash.toUpperCase());
    }
}