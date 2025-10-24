package Vehicle;

public class Vehicle {
    private String make;
    private String model;
    private int year;

    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Getters (optional, for subclasses or other uses)
    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    // Method to display vehicle details (can be overridden)
    public void displayDetails() {
        System.out.println("Vehicle: " + year + " " + make + " " + model);
    }
}
