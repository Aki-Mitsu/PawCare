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

        System.out.println("🐾 Welcome to PawCare 🐾");

        while(user == null) {
            System.out.println("\n1. Login\n2. Register");
            System.out.print("Choose option: ");
            switch(scanner.nextLine()) {
                case "1": user = AuthService.login(scanner); break;
                case "2": user = AuthService.register(scanner); break;
                default: System.out.println("Invalid choice.");
            }
        }

        PetManager petManager = new PetManager();
        petManager.getPets().addAll(FileHandler.loadPets(user.getUsername()));

        boolean running = true;
        while(running) {
            System.out.println("\n===== Menu =====");
            System.out.println("1. Add Pet");
            System.out.println("2. View Pets");
            System.out.println("3. Remove Pet");
            System.out.println("4. Save & Exit");
            System.out.println("\n==============");
            System.out.print("Enter choice: ");
            switch(scanner.nextLine()) {
                case "1":
                    System.out.println("\nSelect Pet Type:");
                    System.out.println("1. Dog");
                    System.out.println("2. Cat");
                    System.out.println("3. Rabbit");
                    System.out.println("4. Hamster");
                    System.out.print("Enter choice (1-4): ");

                    int choice;
                    try {
                        choice = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a number.");
                        continue;
                    }

                    String name;
                    while (true) {
                        System.out.print("Pet Name: ");
                        name = scanner.nextLine();

                        if (name.matches("[A-Za-z ]+")) break;
                        System.out.println("Invalid input. Name must contain letters only.");
                    }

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
                    System.out.println("Pet added!");
                    break;

                case "2": petManager.displayPets(); break;

                case "3":
                    if(petManager.getPets().isEmpty()) {
                        System.out.println("No pets to remove.");
                        break;
                    }
                    petManager.displayPets();
                    System.out.print("Enter pet number to remove: ");
                    try {
                        int index = Integer.parseInt(scanner.nextLine()) - 1;
                        if(petManager.removePet(index)) System.out.println("Pet removed!");
                        else System.out.println("Invalid number.");
                    } catch(Exception e) { System.out.println("Invalid input."); }
                    break;

                case "4":
                    FileHandler.savePets(user.getUsername(), petManager.getPets());
                    System.out.println("Data saved. Goodbye" + user.getUsername() + "!");
                    running = false;
                    break;

                default: System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
