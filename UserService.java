/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Student
 */
public class UserService {



    private static Map<String, User> userDatabase = new HashMap<>();
    
    // Check username format (contains underscore, max 5 characters)
    public static boolean checkUserName(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }
    
    // Check password complexity
    public static boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            if (Character.isDigit(c)) hasNumber = true;
            if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        
        return hasCapital && hasNumber && hasSpecial;
    }
    
    // Check cell phone number with international code
    public static boolean checkCellPhoneNumber(String cellNumber) {
        if (cellNumber == null) return false;
        // Regex for international code (+XX) followed by 7-10 digits
        Pattern pattern = Pattern.compile("^\\+\\d{1,3}\\d{7,10}$");
        Matcher matcher = pattern.matcher(cellNumber);
        return matcher.matches();
    }
    
    // Register new user
    public static String registerUser(String username, String password, String cellNumber) {
        // Check username
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        // Check password
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that your password meets the complexity requirements.\n" +
                   "Password must be at least 8 characters long, contain a capital letter, a number, and a special character.";
        }
        
        // Check cell phone
        if (!checkCellPhoneNumber(cellNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.\n" +
                   "Please use format: +27XXXXXXXXX";
        }
        
        // Check if username already exists
        if (userDatabase.containsKey(username)) {
            return "Username already exists. Please choose a different username.";
        }
        
        // Register user
        User newUser = new User(username, password, cellNumber);
        userDatabase.put(username, newUser);
        return "User registered successfully!";
    }
    
    // Login user
    public static boolean loginUser(User user, String username, String password) {
        if (userDatabase.containsKey(username)) {
            User registeredUser = userDatabase.get(username);
            if (registeredUser.getPassword().equals(password)) {
                user.setUsername(username);
                user.setPassword(password);
                user.setCellNumber(registeredUser.getCellNumber());
                user.setLoggedIn(true);
                return true;
            }
        }
        return false;
    }
    
    // Validate cell phone and return appropriate message - FIXED METHOD
    public static String validateAndGetMessage(String cellNumber) {
        if (checkCellPhoneNumber(cellNumber)) {
            return "✓ Cell phone number successfully captured.";
        } else {
            return "✗ Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    // Get user by username
    public static User getUser(String username) {
        return userDatabase.get(username);
    }
    
    // Check if user exists
    public static boolean userExists(String username) {
        return userDatabase.containsKey(username);
    }
}