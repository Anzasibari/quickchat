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
public class ChatApp {
    


    private List<Message> sentMessages;
    private List<Message> storedMessages;
    private int totalMessagesSent;
    private int totalMessagesStored;
    private Random random;
    
    public ChatApp() {
        this.sentMessages = new ArrayList<>();
        this.storedMessages = new ArrayList<>();
        this.totalMessagesSent = 0;
        this.totalMessagesStored = 0;
        this.random = new Random();
        loadStoredMessagesFromFile();
    }
    
    // Generate unique message ID (10-digit number)
    public String generateMessageID() {
        return String.format("%010d", random.nextInt(1000000000));
    }
    
    // Create message hash
    public String createMessageHash(String messageID, int messageNumber, String messageText) {
        // First two digits of message ID
        String firstTwo = messageID.substring(0, 2);
        
        // Get first and last words of message
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        
        return firstTwo + ":" + messageNumber + ":" + firstWord + lastWord;
    }
    
    // Validate message length
    public String validateMessage(String message) {
        if (message.length() <= 250) {
            return "✓ Message ready to send.";
        } else {
            int excess = message.length() - 250;
            return "✗ Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }
    
    // Create new message
    public Message createMessage(String recipientNumber, String messageText) {
        String messageID = generateMessageID();
        int messageNumber = totalMessagesSent + totalMessagesStored;
        String messageHash = createMessageHash(messageID, messageNumber, messageText);
        
        return new Message(messageID, messageHash, recipientNumber, messageText, messageNumber);
    }
    
    // Send message
    public String sendMessage(Message message) {
        message.setStatus("sent");
        sentMessages.add(message);
        totalMessagesSent++;
        return "✓ Message successfully sent.";
    }
    
    // Store message
    public String storeMessage(Message message) {
        message.setStatus("stored");
        storedMessages.add(message);
        totalMessagesStored++;
        saveStoredMessagesToFile();
        return "✓ Message successfully stored.";
    }
    
    // Display all sent messages
    public void displayAllMessages() {
        if (sentMessages.isEmpty()) {
            System.out.println("No messages have been sent yet.");
            return;
        }
        
        System.out.println("\n=== All Sent Messages ===");
        System.out.println("Total: " + totalMessagesSent + " messages\n");
        
        for (int i = 0; i < sentMessages.size(); i++) {
            Message msg = sentMessages.get(i);
            System.out.println((i + 1) + ". " + msg);
            System.out.println("   Full Message: " + msg.getMessageText());
            System.out.println("   Recipient: " + msg.getRecipientNumber());
            System.out.println("   Hash: " + msg.getMessageHash());
            System.out.println("   ID: " + msg.getMessageID());
            System.out.println("   ---");
        }
    }
    
    // Display stored messages
    public void displayStoredMessages() {
        if (storedMessages.isEmpty()) {
            System.out.println("No messages have been stored.");
            return;
        }
        
        System.out.println("\n=== Stored Messages ===");
        System.out.println("Total: " + totalMessagesStored + " messages\n");
        
        for (int i = 0; i < storedMessages.size(); i++) {
            Message msg = storedMessages.get(i);
            System.out.println((i + 1) + ". " + msg);
            System.out.println("   Full Message: " + msg.getMessageText());
            System.out.println("   Recipient: " + msg.getRecipientNumber());
            System.out.println("   ---");
        }
    }
    
    // Save stored messages to file
    private void saveStoredMessagesToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("stored_messages.txt"))) {
            for (Message msg : storedMessages) {
                writer.println("Message ID: " + msg.getMessageID());
                writer.println("Message Hash: " + msg.getMessageHash());
                writer.println("Recipient: " + msg.getRecipientNumber());
                writer.println("Message: " + msg.getMessageText());
                writer.println("Status: " + msg.getStatus());
                writer.println("Timestamp: " + msg.getTimestamp());
                writer.println("---");
            }
        } catch (IOException e) {
            System.out.println("Error saving messages: " + e.getMessage());
        }
    }
    
    // Load stored messages from file
    private void loadStoredMessagesFromFile() {
        File file = new File("stored_messages.txt");
        if (!file.exists()) {
            return;
        }
        
        try (Scanner fileScanner = new Scanner(file)) {
            String messageID = "", messageHash = "", recipient = "", messageText = "", status = "", timestamp = "";
            
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                
                if (line.equals("---")) {
                    if (!messageID.isEmpty()) {
                        Message msg = new Message(messageID, messageHash, recipient, messageText, storedMessages.size());
                        msg.setStatus(status);
                        storedMessages.add(msg);
                        totalMessagesStored++;
                        
                        // Reset for next message
                        messageID = messageHash = recipient = messageText = status = timestamp = "";
                    }
                } else if (line.startsWith("Message ID: ")) {
                    messageID = line.substring(12);
                } else if (line.startsWith("Message Hash: ")) {
                    messageHash = line.substring(14);
                } else if (line.startsWith("Recipient: ")) {
                    recipient = line.substring(11);
                } else if (line.startsWith("Message: ")) {
                    messageText = line.substring(9);
                } else if (line.startsWith("Status: ")) {
                    status = line.substring(8);
                } else if (line.startsWith("Timestamp: ")) {
                    timestamp = line.substring(11);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading messages: " + e.getMessage());
        }
    }
    
    // Get sent messages list
    public List<Message> getSentMessages() {
        return sentMessages;
    }
    
    // Get total messages sent
    public int getTotalMessagesSent() {
        return totalMessagesSent;
    }
    
    // Get total messages stored
    public int getTotalMessagesStored() {
        return totalMessagesStored;
    }
}

