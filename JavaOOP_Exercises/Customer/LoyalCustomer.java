package Customer;

public class LoyalCustomer extends Customer {
    private double discountRate; // e.g., 0.1 for 10%

    public LoyalCustomer(String name, String email, double discountRate) {
        super(name, email);
        this.discountRate = discountRate;
    }

    // Apply discount to a purchase amount
    public double applyDiscount(double amount) {
        if (amount < 0) {
            System.out.println("Amount must be positive.");
            return 0;
        }
        double discountedAmount = amount * (1 - discountRate);
        System.out.printf("Original amount: $%.2f, after %.2f%% discount: $%.2f%n", 
                          amount, discountRate * 100, discountedAmount);
        return discountedAmount;
    }

    @Override
    public void displayCustomerInfo() {
        super.displayCustomerInfo();
        System.out.printf("Discount Rate: %.2f%%%n", discountRate * 100);
    }
}
