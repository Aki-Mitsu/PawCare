package PawCare;

import model.User;
import model.Pet;
import model.Dog;
import model.Cat;
import model.Rabbit;
import model.Hamster;
import system.AuthService;
import system.PetManager;
import data.FileHandler;
import java.util.Scanner;
public class PawCare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user = null;

        // Welcome message
        System.out.println("╔═══════════════════════════════╗");
        System.out.println("║\tWelcome to PawCare\t║");
        System.out.println("╚═══════════════════════════════╝");

        // Login and Register loop until user successfully logs in
        while(user == null) {
            System.out.println("║\tChoose option: \t\t║");
            System.out.println("║\t\t\t\t║");
            System.out.println("║\t1. Login\t\t║\n║\t2. Register\t\t║");
            System.out.print("║\t\t\t\t║");
            System.out.println("\n╚═══════════════════════════════╝");
            // Handle user choice for login or registration
            switch(scanner.nextLine()) {
                case "1": user = AuthService.login(scanner); break;
                case "2": user = AuthService.register(scanner); break;
                default: 
                        System.out.println("Invalid choice.");
                        System.out.println("╔═══════════════════════════════╗");
            }
        }

        // Initialize PetManager and load saved pets for the logged-in user
        PetManager petManager = new PetManager();
        petManager.getPets().addAll(FileHandler.loadPets(user.getUsername()));

        boolean running = true;
        while(running) {
            // Display main menu
            System.out.println("╔═══════════════════════════════╗");
            System.out.println("║\t    Menu\t\t║");
            System.out.println("╚═══════════════════════════════╝");
            System.out.println("║\t\t\t\t║");
            System.out.println("║\t1. Add Pet\t\t║");
            System.out.println("║\t2. View Pets\t\t║");
            System.out.println("|\t3. Remove Pet\t\t║");
            System.out.println("║\t4. Save & Exit\t\t║");
            System.out.println("║\t\t\t\t║");
            System.out.println("╚═══════════════════════════════╝");
            System.out.print("Enter choice: ");
            switch(scanner.nextLine()) {
                // 1. Add Pet
                case "1":
                    System.out.println("╔═══════════════════════════════╗");
                    System.out.println("║\t   Select Paw Type:\t║");
                    System.out.println("╚═══════════════════════════════╝");
                    System.out.println("║\t\t\t\t║");
                    System.out.println("║\t1. Dog\t\t\t║");
                    System.out.println("║\t2. Cat\t\t\t║");
                    System.out.println("║\t3. Rabbit\t\t║");
                    System.out.println("║\t4. Hamster\t\t║");
                    System.out.println("║\t\t\t\t║");
                    System.out.println("╚═══════════════════════════════╝");
                    System.out.print("Enter choice (1-4): ");

                    int choice;
                    try {
                        choice = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a number.");
                        continue;
                    }

                    // Get pet name with validation (letters only)
                    String name;
                    while (true) {
                        System.out.print("Pet Name: ");
                        name = scanner.nextLine();

                        if (name.matches("[A-Za-z ]+")) break;
                        System.out.println("Invalid input. Name must contain letters only.");
                    }

                    // Get pet age with validation (non-negative integers)
                    int age;
                    while (true) {
                        System.out.print("Pet Age: ");
                        try {
                            age = Integer.parseInt(scanner.nextLine());
                            if (age >= 0) break;
                            System.out.println("Age cannot be negative.");
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number.");
                        }
                    }

                    Pet pet = null;
                    switch(choice) {
                        case 1: pet = new Dog(name, age); break;
                        case 2: pet = new Cat(name, age); break;
                        case 3: pet = new Rabbit(name, age); break;
                        case 4: pet = new Hamster(name, age); break;
                        default:
                            System.out.println("Invalid choice.");
                            continue;
                    }

                    petManager.addPet(pet);
                    System.out.println("═════════════════════════════════");
                    System.out.println(" Pet added!");
                    System.out.println();
                    // Display pet care details and tips
                    pet.displayDetails();
                    break;
                
                // 2. View Pets
                case "2": petManager.displayPets(); break;
                
                // 3. Remove Pet
                case "3":
                    if(petManager.getPets().isEmpty()) {
                        System.out.println("No pets to remove.");
                        break;
                    }
                    petManager.displayPets();
                    System.out.println("═════════════════════════════════");
                    System.out.print("Enter pet number to remove: ");
                    
                    try {
                        int index = Integer.parseInt(scanner.nextLine()) - 1;
                        if(petManager.removePet(index)) System.out.println("Pet removed!");
                        else System.out.println("Invalid number.");
                    } catch(Exception e) { System.out.println("Invalid input."); }
                    break;

                // 4. Save & Exit
                case "4":
                    System.out.println("╔═══════════════════════════════╗");
                    FileHandler.savePets(user.getUsername(), petManager.getPets());
                    System.out.println("║Data saved. Goodbye " + user.getUsername() + "!\t║");
                    running = false;
                    System.out.println("╚═══════════════════════════════╝");

                    break;

                default: System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}
