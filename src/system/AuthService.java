package system;

import model.User;
import data.FileHandler;
import java.util.Scanner;

public class AuthService {

    public static User login(Scanner scanner) {
        System.out.println("\n===== User Login =====");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = FileHandler.authenticate(username, password);
        if(user != null) {
            System.out.println(" Login Successful! Welcome, " + username + "!");
            return user;
        } else {
            System.out.println(" Login failed. Try again or register.");
            return null;
        }
    }

    public static User register(Scanner scanner) {
        System.out.println("\n===== Register New Account =====");
        System.out.print("Choose Username: ");
        String username = scanner.nextLine();
        System.out.print("Choose Password: ");
        String password = scanner.nextLine();

        User user = new User(username, password);
        FileHandler.saveUser(user);
        System.out.println(" Account registered successfully!");
        return user;
    }
}