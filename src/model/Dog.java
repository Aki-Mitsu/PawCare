package model;

// Dog class extends Pet and provides specific care tips
public class Dog extends Pet {
    public Dog(String name, int age) {
        super(name, age);
    }

    // Returns the type of pet
    public String getType() {
        return "Dog";
    }

    // Feeding advice for dogs
    @Override
    public String getFeedingTip() {
        return "Feed dogs twice a day with balanced protein-rich meals.";
    }

    // Exercise advice for dogs
    @Override
    public String getExerciseTip() {
        return "Walk your dog at least 30 minutes daily.";
    }

    // Grooming advice for dogs
    @Override
    public String getGroomingTip() {
        return "Brush your dog’s fur weekly to avoid shedding.";
    }
}
