/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author Student
 */


public class Message {
    private String messageID;
    private String messageHash;
    private String recipientNumber;
    private String messageText;
    private String status;
    private int messageNumber;
    private String timestamp;
    private String senderInfo;
    
    public Message(String messageID, String messageHash, String recipientNumber, 
                   String messageText, int messageNumber) {
        this.messageID = messageID;
        this.messageHash = messageHash;
        this.recipientNumber = recipientNumber;
        this.messageText = messageText;
        this.messageNumber = messageNumber;
        this.status = "pending";
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.senderInfo = "System";
    }
    
    // Check if message ID is not more than ten characters
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }
    
    // Check recipient cell number
    public String checkRecipientCell() {
        if (UserService.checkCellPhoneNumber(recipientNumber)) {
            return "✓ Cell phone number successfully captured.";
        } else {
            return "✗ Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    // Getters and Setters
    public String getMessageID() { 
        return messageID; 
    }
    
    public void setMessageID(String messageID) {
        this.messageID = messageID;
    }
    
    public String getMessageHash() { 
        return messageHash; 
    }
    
    public void setMessageHash(String messageHash) {
        this.messageHash = messageHash;
    }
    
    public String getRecipientNumber() { 
        return recipientNumber; 
    }
    
    public void setRecipientNumber(String recipientNumber) {
        this.recipientNumber = recipientNumber;
    }
    
    public String getMessageText() { 
        return messageText; 
    }
    
    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
    
    public int getMessageNumber() {
        return messageNumber;
    }
    
    public String getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
    
    public String getSenderInfo() {
        return senderInfo;
    }
    
    public void setSenderInfo(String senderInfo) {
        this.senderInfo = senderInfo;
    }
    
    @Override
    public String toString() {
        return String.format("ID: %s | Hash: %s | To: %s | Message: %s | Status: %s | Time: %s",
                messageID, messageHash, recipientNumber, 
                messageText.length() > 50 ? messageText.substring(0, 47) + "..." : messageText,
                status, timestamp);
    }
}