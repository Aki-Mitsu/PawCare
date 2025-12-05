package system;

import model.Pet;
import java.util.ArrayList;

public class PetManager {

    private ArrayList<Pet> pets = new ArrayList<>();

    public ArrayList<Pet> getPets() {
        return pets;
    }

    // Add a pet to the list
    public void addPet(Pet pet) {
        pets.add(pet);
    }

    // Display all pets
    public void displayPets() {
        if (pets.isEmpty()) {
            System.out.println("No pets found.");
            return;
        }

        System.out.println("\n═══════════════ Your Pets ═══════════════");
        for (int i = 0; i < pets.size(); i++) {
            System.out.println((i + 1) + ". " + pets.get(i));
        }
    }

    // Remove pet by index
    public boolean removePet(int index) {
        if (index >= 0 && index < pets.size()) {
            pets.remove(index);
            return true;
        }
        return false;
    }
}
