package model;

// Abstract class representing a generic Pet
public abstract class Pet {
    private String name;
    private int age; 

    // Constructor to initialize name and age
    public Pet(String name, int age) {
        this.name = name;
        this.age = age;
    }
    // Getter method for pets name and age
    public String getName() {return name;}
    public int getAge() {return age;}

    // Returns the type of pet as the class name
    public String getType() {return this.getClass().getSimpleName();}

    // Abstract methods for subclasses to provide specific care tips
    public abstract String getFeedingTip();  // Feeding instructions for the pet
    public abstract String getExerciseTip(); // Exercise advice for the pet
    public abstract String getGroomingTip(); // Grooming instructions for the pet

    // Method to display all details and care tips for the pet
    public void displayDetails() {
        System.out.println("═════════════════════════════════ Pet Care Details ═════════════════════════════════");
        System.out.println(" Name: " + name);
        System.out.println(" Age: " + age);
        System.out.println(" Feeding Tip: " + getFeedingTip());
        System.out.println(" Exercise Tip: " + getExerciseTip());
        System.out.println(" Grooming Tip: " + getGroomingTip());
        System.out.println("════════════════════════════════════════════════════════════════════════════════════");
    }

    // Overrides the default toString method to show pet type, name, and age
    @Override
    public String toString() {
       return getType() + " - Name: " + name + "\t Age: " + age;
       

    }
}
