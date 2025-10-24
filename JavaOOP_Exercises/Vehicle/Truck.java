package Vehicle;

public class Truck extends Vehicle {
    private double payloadCapacity; // in tons

    public Truck(String make, String model, int year, double payloadCapacity) {
        super(make, model, year);
        this.payloadCapacity = payloadCapacity;
    }

    public double getPayloadCapacity() {
        return payloadCapacity;
    }

    @Override
    public void displayDetails() {
        System.out.printf("Truck: %d %s %s, Payload Capacity: %.2f tons%n",
                getYear(), getMake(), getModel(), payloadCapacity);
    }
}
