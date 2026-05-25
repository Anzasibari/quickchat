/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;
  import java.util.*;
import java.io.*;
/**
 *
 * @author Student
 */
public class MessageService {
  


    private List<Message> sentMessages = new ArrayList<>();
    private int totalMessagesSent = 0;
    
    public void sendMessages(int numMessages, Scanner scanner) {
        for (int i = 0; i < numMessages; i++) {
            System.out.println("\n--- Message " + (i + 1) + " ---");
            
            // Auto-generate MessageID (10-digit random number)
            String messageID = generateMessageID();
            System.out.println("Message ID generated: " + messageID);
            
            // Get recipient number
            System.out.print("Enter recipient number (with international code, e.g., +27718693002): ");
            String recipientNumber = scanner.nextLine();
            String checkResult = checkRecipientCell(recipientNumber);
            System.out.println(checkResult);
            
            if (checkResult.contains("incorrectly formatted")) {
                i--;
                continue;
            }
            
            // Get message
            System.out.print("Enter your message (max 250 characters): ");
            String messageText = scanner.nextLine();
            String messageCheckResult = checkMessageLength(messageText);
            System.out.println(messageCheckResult);
            
            if (messageCheckResult.contains("exceeds")) {
                i--;
                continue;
            }
            
            // Generate message hash
            String messageHash = createMessageHash(messageID, i, messageText);
            System.out.println("Message Hash: " + messageHash);
            
            // Test message hash with test case
            testMessageHash(messageID, i, messageText);
            
            // Create message object
            Message message = new Message(messageID, messageHash, recipientNumber, messageText, i);
            
            // Ask for send/store/disregard
            String choiceResult = sentMessageOptions(scanner, message);
            
            if (choiceResult.equals("sent")) {
                sentMessages.add(message);
                totalMessagesSent++;
                System.out.println("\"Message successfully sent.\"");
                displayMessageDetails(message);
            } else if (choiceResult.equals("stored")) {
                storeMessageInJson(message);
                System.out.println("\"Message successfully stored.\"");
            } else if (choiceResult.equals("disregarded")) {
                System.out.println("\"Press 0 to delete the message\"");
                System.out.println("Message disregarded.");
            }
        }
        
        System.out.println("\nTotal number of messages sent: " + totalMessagesSent);
        displayAllMessages();
    }
    
    private String generateMessageID() {
        Random random = new Random();
        return String.format("%010d", random.nextInt(1000000000));
    }
    
    private String checkRecipientCell(String recipientNumber) {
        if (UserService.checkCellPhoneNumber(recipientNumber)) {
            return "\"Cell phone number successfully captured.\"";
        } else {
            return "\"Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.\"";
        }
    }
    
    private String checkMessageLength(String message) {
        if (message.length() <= 250) {
            return "Success: \"Message ready to send.\"";
        } else {
            int excess = message.length() - 250;
            return "Failure: \"Message exceeds 250 characters by " + excess + "; please reduce the size.\"";
        }
    }
    
    private String createMessageHash(String messageID, int messageNumber, String messageText) {
        // First two numbers of message ID
        String firstTwo = messageID.substring(0, 2);
        
        // Get first and last words of message
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        
        return firstTwo + ":" + messageNumber + ":" + firstWord + lastWord;
    }
    
    private void testMessageHash(String messageID, int messageNumber, String messageText) {
        // Test Case 1 from the specification
        String testMessageID = "0012345678";
        String testMessageText = "Hi Tonight";
        String expectedHash = "00:0:HITONIGHT";
        String actualHash = createMessageHash(testMessageID, 0, testMessageText);
        
        System.out.println("Testing message hash - Expected: " + expectedHash + 
                          ", Got: " + actualHash);
        if (expectedHash.equals(actualHash)) {
            System.out.println("Message hash test passed!");
        }
    }
    
    private String sentMessageOptions(Scanner scanner, Message message) {
        System.out.println("\nChoose an option:");
        System.out.println("1. Send Message");
        System.out.println("2. Disregard Message");
        System.out.println("3. Store Message");
        System.out.print("Your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                return "sent";
            case 2:
                return "disregarded";
            case 3:
                return "stored";
            default:
                System.out.println("Invalid choice. Message disregarded.");
                return "disregarded";
        }
    }
    
    private void displayMessageDetails(Message message) {
        System.out.println("\n=== Message Details ===");
        System.out.println("Message ID: " + message.getMessageID());
        System.out.println("Message Hash: " + message.getMessageHash());
        System.out.println("Recipient: " + message.getRecipientNumber());
        System.out.println("Message: " + message.getMessageText());
    }
    
    public void displayAllMessages() {
        if (sentMessages.isEmpty()) {
            return;
        }
        
        System.out.println("\n=== All Sent Messages ===");
        for (Message message : sentMessages) {
            System.out.println("Message ID: " + message.getMessageID() + 
                             ", Hash: " + message.getMessageHash() + 
                             ", Recipient: " + message.getRecipientNumber() + 
                             ", Message: " + message.getMessageText());
        }
    }
    
    private void storeMessageInJson(Message message) {
        try {
            // Creating a simple JSON-like string storage
            // Note: For full JSON support, add json library
            File file = new File("stored_messages.txt");
            FileWriter writer = new FileWriter(file, true);
            writer.write("MessageID: " + message.getMessageID() + "\n");
            writer.write("MessageHash: " + message.getMessageHash() + "\n");
            writer.write("Recipient: " + message.getRecipientNumber() + "\n");
            writer.write("Message: " + message.getMessageText() + "\n");
            writer.write("Status: " + message.getStatus() + "\n");
            writer.write("Timestamp: " + new Date() + "\n");
            writer.write("---\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }
    
    public int returnTotalMessages() {
        return totalMessagesSent;
    }
    
    public String printMessages() {
        StringBuilder result = new StringBuilder();
        for (Message message : sentMessages) {
            result.append("Message ID: ").append(message.getMessageID())
                  .append(", Hash: ").append(message.getMessageHash())
                  .append(", Recipient: ").append(message.getRecipientNumber())
                  .append(", Message: ").append(message.getMessageText())
                  .append("\n");
        }
        return result.toString();
    }
}

