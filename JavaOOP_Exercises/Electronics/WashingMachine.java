package Electronics;

public class WashingMachine extends ElectronicsProduct {
    private int warrantyPeriod; // in months

    public WashingMachine(String productId, String name, double price, int warrantyPeriod) {
        super(productId, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    // Extend warranty by given months
    public void extendWarranty(int additionalMonths) {
        if (additionalMonths > 0) {
            warrantyPeriod += additionalMonths;
            System.out.printf("Warranty extended by %d months. New warranty period: %d months%n", additionalMonths, warrantyPeriod);
        } else {
            System.out.println("Invalid extension period.");
        }
    }

    public int getWarrantyPeriod() {
        return warrantyPeriod;
    }

    @Override
    public void displayProductInfo() {
        super.displayProductInfo();
        System.out.println("Warranty Period: " + warrantyPeriod + " months");
    }
}
