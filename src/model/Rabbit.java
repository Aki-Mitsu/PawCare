package model;

// Rabbit class extends Pet and provides rabbit-specific care tips
public class Rabbit extends Pet {
    public Rabbit(String name, int age) {
        super(name, age);
    }

    // Returns the type of pet
    public String getType() {
        return "Rabbit";
    }

    // Feeding advice for rabbits
    @Override
    public String getFeedingTip() {
        return "Feed rabbits mostly hay with fresh leafy greens.";
    }

    // Exercise advice for rabbits
    @Override
    public String getExerciseTip() {
        return "Let your rabbit hop freely in a safe open area daily.";
    }

    // Grooming advice for rabbits
    @Override
    public String getGroomingTip() {
        return "Groom gently and check their nails regularly.";
    }
}
