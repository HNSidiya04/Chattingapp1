/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chattingapp1;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Message {

    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String message;
    private String messageHash;

    private static int totalMessagesSent = 0;
    private static List<Message> sentMessages = new ArrayList<>();

    public Message(String recipient, String message) {
        this.messageID       = generateMessageID();
        this.recipient       = recipient;
        this.message         = message;
        this.numMessagesSent = totalMessagesSent + 1;
        this.messageHash     = createMessageHash();
    }

    private String generateMessageID() {
        Random rand = new Random();
        long id = (long)(rand.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    public String checkRecipientCell() {
        if (recipient != null
                && recipient.startsWith("+")
                && recipient.length() >= 10
                && recipient.length() <= 13) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain "
             + "an international code. Please correct the number and try again.";
    }

    public String createMessageHash() {
        String[] words   = message.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord  = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");
        String hash      = messageID.substring(0, 2) + ":"
                         + numMessagesSent + ":"
                         + firstWord + lastWord;
        return hash.toUpperCase();
    }

    public String SentMessage(int action) {
        switch (action) {
            case 1:
                totalMessagesSent++;
                this.numMessagesSent = totalMessagesSent;
                this.messageHash     = createMessageHash(); // recalculate with correct count
                sentMessages.add(this);
                return "Message successfully sent.";
            case 2:
                return "Message disregarded."; 
            case 3:
                totalMessagesSent++;                       
                this.numMessagesSent = totalMessagesSent;
                this.messageHash     = createMessageHash();
                sentMessages.add(this);                     
                storeMessage();
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }

    public static String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }
        StringBuilder sb = new StringBuilder();
        for (Message m : sentMessages) {
            sb.append("Message ID:   ").append(m.messageID).append("\n");
            sb.append("Message Hash: ").append(m.messageHash).append("\n");
            sb.append("Recipient:    ").append(m.recipient).append("\n");
            sb.append("Message:      ").append(m.message).append("\n");
            sb.append("----------------------------\n");
        }
        return sb.toString();
    }

    
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    @SuppressWarnings("unchecked")
    public void storeMessage() {
        JSONObject obj = new JSONObject();
        obj.put("MessageID",   messageID);
        obj.put("MessageHash", messageHash);
        obj.put("Recipient",   recipient);
        obj.put("Message",     message);

        JSONArray list = new JSONArray();
        list.add(obj);

        try (FileWriter file = new FileWriter("messages.json", true)) {
            file.write(list.toJSONString());
            file.write("\n");
            
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    public String getMessageID()                  { return messageID; }
    public String getRecipient()                  { return recipient; }
    public String getMessage()                    { return message; }
    public String getMessageHash()                { return messageHash; }
    public int    getNumMessagesSent()            { return numMessagesSent; }
    public static List<Message> getSentMessages() { return sentMessages; }
}
    
