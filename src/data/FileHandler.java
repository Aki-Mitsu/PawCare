package data;

import model.User;
import model.Pet;
import model.Dog;
import model.Cat;
import model.Rabbit;
import model.Hamster;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String USER_FILE = "users.txt";  
    private static final String PET_FOLDER = "pets_data";

    static {
        File folder = new File(PET_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }
    }

    // ==========================================
    // USER FUNCTIONS
    // ==========================================

    // Save a new user (append to users.txt)
    public static void saveUser(User user) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE, true))) {
            writer.write(user.getUsername() + "," + user.getPassword());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }

    // Authenticate user
    public static User authenticate(String username, String password) {
        File file = new File(USER_FILE);
        if (!file.exists()) return null;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 2 && data[0].equals(username) && data[1].equals(password)) {
                    return new User(username, password);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading users: " + e.getMessage());
        }

        return null;
    }

    // ==========================================
    // PET FUNCTIONS
    // ==========================================

    // Save pets for a user
    public static void savePets(String username, ArrayList<Pet> pets) {
        File file = new File(PET_FOLDER + "/" + username + "_pets.txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Pet pet : pets) {
                writer.write(pet.getType() + "," + pet.getName() + "," + pet.getAge());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving pets: " + e.getMessage());
        }
    }

    // Load pets for a user
    public static ArrayList<Pet> loadPets(String username) {
        ArrayList<Pet> pets = new ArrayList<>();
        File file = new File(PET_FOLDER + "/" + username + "_pets.txt");

        if (!file.exists()) return pets;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length != 3) continue;

                String type = data[0];
                String name = data[1];
                int age = Integer.parseInt(data[2]);

                Pet pet = null;
                switch (type) {
                    case "Dog": pet = new Dog(name, age); break;
                    case "Cat": pet = new Cat(name, age); break;
                    case "Rabbit": pet = new Rabbit(name, age); break;
                    case "Hamster": pet = new Hamster(name, age); break;
                }

                if (pet != null) pets.add(pet);
            }
        } catch (Exception e) {
            System.out.println("Error loading pets: " + e.getMessage());
        }

        return pets;
    }
}
