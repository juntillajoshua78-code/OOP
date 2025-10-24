package Customer;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String email;
    private List<Double> purchaseHistory;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.purchaseHistory = new ArrayList<>();
    }

    // Add a purchase amount to history
    public void addPurchase(double amount) {
        if (amount > 0) {
            purchaseHistory.add(amount);
            System.out.printf("Added purchase: $%.2f%n", amount);
        } else {
            System.out.println("Purchase amount must be positive.");
        }
    }

    // Calculate total expenditure
    public double getTotalExpenditure() {
        double total = 0;
        for (double purchase : purchaseHistory) {
            total += purchase;
        }
        return total;
    }

    // Display customer info and total spent
    public void displayCustomerInfo() {
        System.out.println("Customer: " + name);
        System.out.println("Email: " + email);
        System.out.printf("Total Expenditure: $%.2f%n", getTotalExpenditure());
    }
}
