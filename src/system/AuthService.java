package system;

import model.User;
import data.FileHandler;
import java.util.Scanner;

public class AuthService {
    // Handles user login
    public static User login(Scanner scanner) {
        System.out.println("╔═══════════════════════════════╗");
        System.out.println("║\tUser Login\t\t║");
        System.out.println("╚═══════════════════════════════╝");
        // Prompt user for username and password
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        // Authenticate credentials using FileHandler
        User user = FileHandler.authenticate(username, password);
        if(user != null) {
            System.out.println("╔════════════════════════════════════╗");
            System.out.println("  Login Successful! Welcome, " + username + "!");
            System.out.println("╚════════════════════════════════════╝");
            return user;
        } else {
            System.out.println("Login failed. Try again or register. ");
            System.out.println("╔═══════════════════════════════╗");

            return null;
        }
    }

    // Handles user registration
    public static User register(Scanner scanner) {
        System.out.println("\n════════ Register New Account ════════");
        // Prompt user to enter a username and password
        System.out.print("Choose Username: ");
        String username = scanner.nextLine();
        System.out.print("Choose Password: ");
        String password = scanner.nextLine();

        // Create a new User object
        User user = new User(username, password);
        // Save the new user using FileHandler
        FileHandler.saveUser(user);
        System.out.println("════════ Account registered successfully! ════════");
        return user;
    }
}