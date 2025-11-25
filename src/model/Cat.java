package model;

// Cat class extends Pet and provides cat-specific care tips
public class Cat extends Pet {
    public Cat(String name, int age) {
        super(name, age);
    }

    // Returns the type of pet
    public String getType() {
        return "Cat";
    }

    // Feeding advice for cats
    @Override
    public String getFeedingTip() {
        return "Give cats small frequent meals with quality cat food.";
    }

    // Exercise advice for cats
    @Override
    public String getExerciseTip() {
        return "Provide toys and short play sessions to keep them active.";
    }

    // Grooming advice for cats
    @Override
    public String getGroomingTip() {
        return "Brush your cat regularly to reduce hairballs.";
    }
}
