package Building;

public class Building {
    private String address;
    private int numberOfFloors;
    private double totalArea; // in square meters

    public Building(String address, int numberOfFloors, double totalArea) {
        this.address = address;
        this.numberOfFloors = numberOfFloors;
        this.totalArea = totalArea;
    }

    public String getAddress() {
        return address;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public double getTotalArea() {
        return totalArea;
    }

    // Method to calculate total rent (to be overridden)
    public double calculateTotalRent() {
        return 0;
    }

    public void displayDetails() {
        System.out.println("Address: " + address);
        System.out.println("Number of Floors: " + numberOfFloors);
        System.out.println("Total Area: " + totalArea + " sq meters");
    }
}
