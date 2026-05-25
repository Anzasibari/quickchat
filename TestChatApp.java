/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

/**
 *
 * @author Student
 */
public class TestChatApp {
    
    
    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("     Running ChatApp Unit Tests");
        System.out.println("=====================================\n");
        
        testUserRegistration();
        testUserLogin();
        testMessageValidation();
        testMessageHash();
        testMessageID();
        testMessageStorage();
        
        System.out.println("\n=====================================");
        System.out.println("     All Tests Completed!");
        System.out.println("=====================================");
    }
    
    public static void testUserRegistration() {
        System.out.println("--- Testing User Registration ---");
        
        // Test valid registration
        String result1 = UserService.registerUser("john_", "Password123!", "+27718693002");
        System.out.println("Valid registration: " + result1);
        
        // Test invalid username
        String result2 = UserService.registerUser("john", "Password123!", "+27718693002");
        System.out.println("Invalid username (no underscore): " + result2);
        
        // Test invalid password
        String result3 = UserService.registerUser("john_", "pass", "+27718693002");
        System.out.println("Invalid password (too short): " + result3);
        
        // Test invalid phone
        String result4 = UserService.registerUser("john_", "Password123!", "08575975889");
        System.out.println("Invalid phone (no international code): " + result4);
        
        System.out.println();
    }
    
    public static void testUserLogin() {
        System.out.println("--- Testing User Login ---");
        
        // Register a user first
        UserService.registerUser("test_", "Test123!", "+27718693002");
        
        // Test valid login
        User testUser = new User("test_", "Test123!", "");
        boolean login1 = UserService.loginUser(testUser, "test_", "Test123!");
        System.out.println("Valid login: " + (login1 ? "SUCCESS" : "FAILED"));
        
        // Test invalid password
        User testUser2 = new User("test_", "WrongPass", "");
        boolean login2 = UserService.loginUser(testUser2, "test_", "WrongPass");
        System.out.println("Invalid password login: " + (login2 ? "SUCCESS" : "FAILED (Expected)"));
        
        // Test non-existent user
        User testUser3 = new User("nonexistent", "pass", "");
        boolean login3 = UserService.loginUser(testUser3, "nonexistent", "pass");
        System.out.println("Non-existent user login: " + (login3 ? "SUCCESS" : "FAILED (Expected)"));
        
        System.out.println();
    }
    
    public static void testMessageValidation() {
        System.out.println("--- Testing Message Validation (250 char limit) ---");
        
        ChatApp chatApp = new ChatApp();
        
        // Test valid message
        String shortMessage = "This is a short message under 250 characters.";
        String result1 = chatApp.validateMessage(shortMessage);
        System.out.println("Valid message (under 250 chars): " + result1);
        
        // Test invalid message - create a 260 character message
        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longMessage.append("A");
        }
        String result2 = chatApp.validateMessage(longMessage.toString());
        System.out.println("Invalid message (over 250 chars): " + result2);
        
        // Calculate excess
        int excess = longMessage.length() - 250;
        System.out.println("Expected excess: 10 characters, Actual excess: " + excess);
        System.out.println("Test " + (excess == 10 ? "PASSED" : "FAILED"));
        
        System.out.println();
    }
    
    public static void testMessageHash() {
        System.out.println("--- Testing Message Hash Generation ---");
        
        ChatApp chatApp = new ChatApp();
        
        // Test Case 1 from specification
        String messageID = "0012345678";
        int messageNumber = 0;
        String messageText = "Hi Tonight";
        String expectedHash = "00:0:HITONIGHT";
        String actualHash = chatApp.createMessageHash(messageID, messageNumber, messageText);
        
        System.out.println("Test Case 1 - Message: 'Hi Tonight'");
        System.out.println("Expected hash: " + expectedHash);
        System.out.println("Actual hash: " + actualHash);
        System.out.println("Result: " + (expectedHash.equals(actualHash) ? "PASSED" : "FAILED"));
        
        // Test Case 2
        String messageID2 = "1234567890";
        int messageNumber2 = 1;
        String messageText2 = "Hello World";
        String expectedHash2 = "12:1:HELLOWORLD";
        String actualHash2 = chatApp.createMessageHash(messageID2, messageNumber2, messageText2);
        
        System.out.println("\nTest Case 2 - Message: 'Hello World'");
        System.out.println("Expected hash: " + expectedHash2);
        System.out.println("Actual hash: " + actualHash2);
        System.out.println("Result: " + (expectedHash2.equals(actualHash2) ? "PASSED" : "FAILED"));
        
        System.out.println();
    }
    
    public static void testMessageID() {
        System.out.println("--- Testing Message ID Validation ---");
        
        ChatApp chatApp = new ChatApp();
        
        // Test message ID generation
        String messageID = chatApp.generateMessageID();
        System.out.println("Generated Message ID: " + messageID);
        System.out.println("Length: " + messageID.length() + " characters");
        System.out.println("Valid (should be 10 chars): " + (messageID.length() == 10 ? "PASSED" : "FAILED"));
        
        // Test valid message ID (<= 10 chars)
        Message validMessage = new Message("1234567890", "00:0:TEST", "+27718693002", "Test", 0);
        System.out.println("\nMessage ID '1234567890' (10 chars): " + 
                          (validMessage.checkMessageID() ? "PASSED" : "FAILED"));
        
        // Test invalid message ID (> 10 chars)
        Message invalidMessage = new Message("12345678901", "00:0:TEST", "+27718693002", "Test", 0);
        System.out.println("Message ID '12345678901' (11 chars): " + 
                          (!invalidMessage.checkMessageID() ? "PASSED (Invalid detected)" : "FAILED"));
        
        System.out.println();
    }
    
    public static void testMessageStorage() {
        System.out.println("--- Testing Message Storage ---");
        
        ChatApp chatApp = new ChatApp();
        
        // Create a test message
        Message testMessage = chatApp.createMessage("+27718693002", "This is a test message for storage");
        
        // Store the message
        String storeResult = chatApp.storeMessage(testMessage);
        System.out.println("Store result: " + storeResult);
        
        // Verify storage
        System.out.println("Total stored messages: " + chatApp.getTotalMessagesStored());
        System.out.println("Storage test: " + (chatApp.getTotalMessagesStored() > 0 ? "PASSED" : "FAILED"));
        
        // Test sending a message
        Message sendMessage = chatApp.createMessage("+27718693002", "This is a test message to send");
        String sendResult = chatApp.sendMessage(sendMessage);
        System.out.println("\nSend result: " + sendResult);
        System.out.println("Total sent messages: " + chatApp.getTotalMessagesSent());
        System.out.println("Send test: " + (chatApp.getTotalMessagesSent() > 0 ? "PASSED" : "FAILED"));
        
        System.out.println();
    }
}

