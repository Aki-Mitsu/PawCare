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

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Feeding Tip: " + getFeedingTip());
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "," + name + "," + age;
    }
}
