package model;

// Hamster class extends Pet and provides hamster-specific care tips
public class Hamster extends Pet {
    public Hamster(String name, int age) {
        super(name, age);
    }

    // Returns the type of pet
    public String getType() {
        return "Hamster";
    }

    // Feeding advice for hamsters
    @Override
    public String getFeedingTip() {
        return "Provide hamster mix and occasional fruits and veggies.";
    }

    // Exercise advice for hamsters
    @Override
    public String getExerciseTip() {
        return "Ensure they have a running wheel for daily activity.";
    }

    // Grooming advice for hamsters
    @Override
    public String getGroomingTip() {
        return "Keep the cage clean and provide sand baths if needed.";
    }
}
