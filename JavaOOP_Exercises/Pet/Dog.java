package Pet;

public class Dog extends Pet {
    private String favoriteToy;

    public Dog(String name, int age, String favoriteToy) {
        super(name, "Dog", age);
        this.favoriteToy = favoriteToy;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Favorite Toy: " + favoriteToy);
        System.out.println("Human Age Equivalent: " + calculateHumanAge() + " years");
    }

    @Override
    public int calculateHumanAge() {
        // Dogs: 1st year = 15, 2nd = 9, then 5 per year
        if (age == 1) return 15;
        if (age == 2) return 15 + 9;
        return 15 + 9 + ((age - 2) * 5);
    }
}
