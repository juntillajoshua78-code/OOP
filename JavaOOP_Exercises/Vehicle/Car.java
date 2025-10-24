package Vehicle;

public class Car extends Vehicle {
    private double trunkSize; // in cubic feet

    public Car(String make, String model, int year, double trunkSize) {
        super(make, model, year);
        this.trunkSize = trunkSize;
    }

    public double getTrunkSize() {
        return trunkSize;
    }

    @Override
    public void displayDetails() {
        System.out.printf("Car: %d %s %s, Trunk Size: %.2f cubic feet%n",
                getYear(), getMake(), getModel(), trunkSize);
    }
}
