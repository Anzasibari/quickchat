/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class Quickchat {

 




    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;
    private static ChatApp chatApp = new ChatApp();
    
    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("     Welcome to QuickChat");
        System.out.println("=====================================");
        
        boolean running = true;
        while (running) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                running = showMainMenu();
            }
        }
        
        System.out.println("Thank you for using QuickChat!");
        scanner.close();
    }
    
    private static void showLoginMenu() {
        System.out.println("\n=== QuickChat Login/Registration ===");
        System.out.println("1. Register New Account");
        System.out.println("2. Login to Existing Account");
        System.out.println("3. Exit Application");
        System.out.print("Choose an option (1-3): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                registerUser();
                break;
            case 2:
                loginUser();
                break;
            case 3:
                System.out.println("Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
    
    private static boolean showMainMenu() {
        System.out.println("\n=== QuickChat Main Menu ===");
        System.out.println("Welcome, " + (currentUser != null ? currentUser.getUsername() : "User") + "!");
        System.out.println("1. Send Message");
        System.out.println("2. View Sent Messages");
        System.out.println("3. View Stored Messages");
        System.out.println("4. Show Total Messages Sent");
        System.out.println("5. Logout");
        System.out.print("Choose an option (1-5): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                sendNewMessage();
                return true;
            case 2:
                viewSentMessages();
                return true;
            case 3:
                viewStoredMessages();
                return true;
            case 4:
                showTotalMessages();
                return true;
            case 5:
                System.out.println("Logging out...");
                currentUser = null;
                return true;
            default:
                System.out.println("Invalid option.");
                return true;
        }
    }
    
    private static void registerUser() {
        System.out.println("\n=== New User Registration ===");
        
        System.out.print("Enter username (max 5 chars, must contain underscore _ ): ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password (8+ chars, 1 capital, 1 number, 1 special char): ");
        String password = scanner.nextLine();
        
        System.out.print("Enter cell phone number (e.g., +27718693002): ");
        String cellNumber = scanner.nextLine();
        
        String result = UserService.registerUser(username, password, cellNumber);
        System.out.println("\n" + result);
        
        if (result.equals("User registered successfully!")) {
            currentUser = new User(username, password, cellNumber);
            System.out.println("\nYou can now login with your credentials.");
        }
    }
    
    private static void loginUser() {
        System.out.println("\n=== User Login ===");
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        // For demo purposes, create a user object
        User loginUser = new User(username, password, "");
        boolean loginResult = UserService.loginUser(loginUser, username, password);
        
        if (loginResult) {
            currentUser = loginUser;
            System.out.println("✓ Successful login! Welcome back, " + username + "!");
        } else {
            System.out.println("✗ Failed login! Invalid username or password.");
        }
    }
    
    private static void sendNewMessage() {
        System.out.println("\n=== Compose New Message ===");
        
        // Get recipient
        System.out.print("Enter recipient's cell number (with international code): ");
        String recipientNumber = scanner.nextLine();
        
        // Validate recipient number
        String validationResult = UserService.validateAndGetMessage(recipientNumber);
        System.out.println(validationResult);
        
        if (validationResult.contains("incorrectly formatted")) {
            return;
        }
        
        // Get message
        System.out.print("Enter your message (max 250 characters): ");
        String messageText = scanner.nextLine();
        
        // Validate message length
        String messageValidation = chatApp.validateMessage(messageText);
        System.out.println(messageValidation);
        
        if (messageValidation.contains("exceeds")) {
            return;
        }
        
        // Get message options
        System.out.println("\nWhat would you like to do with this message?");
        System.out.println("1. Send Message");
        System.out.println("2. Store Message (send later)");
        System.out.println("3. Discard Message");
        System.out.print("Your choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        Message message = chatApp.createMessage(recipientNumber, messageText);
        
        switch (choice) {
            case 1:
                String sendResult = chatApp.sendMessage(message);
                System.out.println(sendResult);
                if (sendResult.contains("successfully sent")) {
                    displayMessageDetails(message);
                }
                break;
            case 2:
                String storeResult = chatApp.storeMessage(message);
                System.out.println(storeResult);
                break;
            case 3:
                System.out.println("Press 0 to delete the message");
                System.out.println("Message discarded.");
                break;
            default:
                System.out.println("Invalid choice. Message discarded.");
        }
    }
    
    private static void viewSentMessages() {
        System.out.println("\n=== Sent Messages ===");
        if (chatApp.getSentMessages().isEmpty()) {
            System.out.println("No messages sent yet.");
        } else {
            chatApp.displayAllMessages();
        }
    }
    
    private static void viewStoredMessages() {
        System.out.println("\n=== Stored Messages ===");
        chatApp.displayStoredMessages();
    }
    
    private static void showTotalMessages() {
        System.out.println("\n=== Message Statistics ===");
        System.out.println("Total messages sent: " + chatApp.getTotalMessagesSent());
        System.out.println("Total messages stored: " + chatApp.getTotalMessagesStored());
    }
    
    private static void displayMessageDetails(Message message) {
        System.out.println("\n--- Message Details ---");
        System.out.println("Message ID: " + message.getMessageID());
        System.out.println("Message Hash: " + message.getMessageHash());
        System.out.println("Recipient: " + message.getRecipientNumber());
        System.out.println("Message: " + message.getMessageText());
        System.out.println("Status: " + message.getStatus());
        System.out.println("Timestamp: " + message.getTimestamp());
    }
}

    

