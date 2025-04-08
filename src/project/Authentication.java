/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author haspinderkaur 08/04/2025
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Authentication {
    
    private Map<String, String> credentials; // Username -> Password

    public Authentication() {
        credentials = new HashMap<>();
        
    }

    public boolean registerPlayer(String username, String password) {
        if (credentials.containsKey(username)) {
            System.out.println("Username already exists.");
            return false;
        }
        if (!isValidPassword(password)) {
            System.out.println("Password does not meet requirements (e.g., minimum length). Please try again.");
            return false;
        }
        credentials.put(username, password);
        System.out.println("Registration successful!");
        return true;
    }

    public GoFishPlayer loginPlayer(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String storedPassword = credentials.get(username);
        if (storedPassword != null && storedPassword.equals(password)) {
            System.out.println("Login successful!");
            return new GoFishPlayer(username);
        } else {
            System.out.println("Invalid username or password.");
            return null;
        }
    }

    private boolean isValidPassword(String password) {
        return password.length() >= 8; // Minimum length of 8
    }
}
    

