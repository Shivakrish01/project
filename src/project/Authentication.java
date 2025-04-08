/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author haspinderkaur 08/04/2025
 */

import java.util.*;

public class Authentication {
    
    private static Map<String, String> credentials = new HashMap<>();

    public static String loginOrRegister(Scanner scanner) {
        System.out.println("Do you have an account? (yes/no)");
        String response = scanner.nextLine().trim().toLowerCase();

        if (response.equals("yes")) {
            return login(scanner);
        } else {
            return register(scanner);
        }
    }

    private static String login(Scanner scanner) {
        while (true) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            // Check if username exists in the map
            if (!credentials.containsKey(username)) {
                System.out.println("Username does not exist. Please register first.");
                return null;  // Return null to indicate the user hasn't registered
            }

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            String storedPassword = credentials.get(username);
            if (storedPassword != null && storedPassword.equals(password)) {
                System.out.println("Login successful!");
                return username;
            } else {
                System.out.println("Invalid username or password. Please try again.");
            }
        }
    }

    private static String register(Scanner scanner) {
        String username;

        while (true) {
            System.out.print("Choose a username: ");
            username = scanner.nextLine();

            if (credentials.containsKey(username)) {
                System.out.println("Username already exists. Please choose a different username.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("Choose a password (min 8 chars): ");
            String password = scanner.nextLine();

            if (password.length() >= 8) {
                credentials.put(username, password); // Store the username and password
                System.out.println("Registration successful!");
                return username;
            } else {
                System.out.println("Password does not meet requirements. Please try again.");
            }
        }
    }
}