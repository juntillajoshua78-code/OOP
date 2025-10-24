package Building;

public class ResidentialBuilding extends Building {
    private int numberOfApartments;
    private double rentPerApartment; // monthly rent per apartment

    public ResidentialBuilding(String address, int numberOfFloors, double totalArea, int numberOfApartments, double rentPerApartment) {
        super(address, numberOfFloors, totalArea);
        this.numberOfApartments = numberOfApartments;
        this.rentPerApartment = rentPerApartment;
    }

    public int getNumberOfApartments() {
        return numberOfApartments;
    }

    public double getRentPerApartment() {
        return rentPerApartment;
    }

    @Override
    public double calculateTotalRent() {
        return numberOfApartments * rentPerApartment;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Apartments: " + numberOfApartments);
        System.out.printf("Rent per Apartment: $%.2f%n", rentPerApartment);
        System.out.printf("Total Rent: $%.2f%n", calculateTotalRent());
    }
}
