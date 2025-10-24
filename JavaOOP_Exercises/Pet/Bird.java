package Pet;

public class Bird extends Pet {
    private double wingspan; // in centimeters

    public Bird(String name, int age, double wingspan) {
        super(name, "Bird", age);
        this.wingspan = wingspan;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Wingspan: " + wingspan + " cm");
        System.out.println("Human Age Equivalent: " + calculateHumanAge() + " years");
    }

    @Override
    public int calculateHumanAge() {
        // For birds, let's assume each year = 4 human years
        return age * 4;
    }
}
