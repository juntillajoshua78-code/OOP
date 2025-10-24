package Pet;

public class Pet {
    protected String name;
    protected String species;
    protected int age; // in animal years

    public Pet(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age + " (animal years)");
    }

    public int calculateHumanAge() {
        // Default multiplier (can be overridden by subclasses)
        return age * 7;
    }
}
