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

    // Folder to store user credentials
    private static final String USER_FOLDER = "src/data/user_data";  
    private static final String USER_FILE = USER_FOLDER + "/users.txt";

    // Folder to store each user's pet data
    private static final String PET_FOLDER = "src/data/pets_data";

    // File to store user credentials
    
    static {
        File folder = new File(PET_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }

        // Ensure the 'data' folder exists for the user file
        File userFileFolder = new File(USER_FOLDER);
        if (!userFileFolder.exists()) {
            userFileFolder.mkdir();
        }
    }

    // USER FUNCTIONS

    /**
     * Saves a new user by appending their username and password to users.txt
     * @param user User object to save
     */
    public static void saveUser(User user) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE, true))) {
            writer.write(user.getUsername() + "," + user.getPassword());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }

    /**
     * Authenticate a user by checking username and password in users.txt
     * @param username Username entered
     * @param password Password entered
     * @return User object if credentials match, otherwise null
     */
    public static User authenticate(String username, String password) {
        File file = new File(USER_FILE);
        if (!file.exists()) return null;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                // Check if both username and password match
                if (data.length == 2 && data[0].equals(username) && data[1].equals(password)) {
                    return new User(username, password);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading users: " + e.getMessage());
        }

        return null; // Return null if authentication fails
    }

    // ==============
    // PET FUNCTIONS
    // ==============

    /**
     * Saves all pets of a user to a file named <username>_pets.txt
     * @param username Owner of the pets
     * @param pets List of pets to save
     */
    public static void savePets(String username, ArrayList<Pet> pets) {
        File file = new File(PET_FOLDER + "/" + username + "_pets.txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Pet pet : pets) {
                // Save pet as CSV: Type,Name,Age
                writer.write(pet.getType() + "," + pet.getName() + "," + pet.getAge());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving pets: " + e.getMessage());
        }
    }

    /**
     * Loads all pets for a given user from their <username>_pets.txt file
     * @param username Owner of the pets
     * @return ArrayList of Pet objects loaded
     */
    public static ArrayList<Pet> loadPets(String username) {
        ArrayList<Pet> pets = new ArrayList<>();
        File file = new File(PET_FOLDER + "/" + username + "_pets.txt");

        // Return empty list if file doesn't exist
        if (!file.exists()) return pets;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                // Skip invalid lines
                if (data.length != 3) continue;

                String type = data[0];
                String name = data[1];
                int age = Integer.parseInt(data[2]);

                Pet pet = null;
                // Create the correct Pet subclass based on type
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
