package model;

public abstract class Pet {
    private String name;
    private int age; 

    public Pet(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public abstract String getFeedingTip();
    public abstract String getExerciseTip();
    public abstract String getGroomingTip();

    public void displayDetails() {
        System.out.println("=== Pet Care Details ===");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Feeding Tip: " + getFeedingTip());
        System.out.println("Exercise Tip: " + getExerciseTip());
        System.out.println("Grooming Tip: " + getGroomingTip());
        System.out.println("========================");
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "," + name + "," + age;
    }
}
