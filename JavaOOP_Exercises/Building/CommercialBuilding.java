package Building;

public class CommercialBuilding extends Building {
    private double officeSpace; // in square meters
    private double rentPerSqMeter; // rent per square meter

    public CommercialBuilding(String address, int numberOfFloors, double totalArea, double officeSpace, double rentPerSqMeter) {
        super(address, numberOfFloors, totalArea);
        this.officeSpace = officeSpace;
        this.rentPerSqMeter = rentPerSqMeter;
    }

    public double getOfficeSpace() {
        return officeSpace;
    }

    public double getRentPerSqMeter() {
        return rentPerSqMeter;
    }

    @Override
    public double calculateTotalRent() {
        return officeSpace * rentPerSqMeter;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf("Office Space: %.2f sq meters%n", officeSpace);
        System.out.printf("Rent per sq meter: $%.2f%n", rentPerSqMeter);
        System.out.printf("Total Rent: $%.2f%n", calculateTotalRent());
    }
}
