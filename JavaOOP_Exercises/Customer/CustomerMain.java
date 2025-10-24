package Customer;

public class CustomerMain {
    public static void main(String[] args) {
        Customer c1 = new Customer("Alice", "alice@example.com");
        c1.addPurchase(100.50);
        c1.addPurchase(250.75);
        c1.displayCustomerInfo();

        System.out.println();

        LoyalCustomer lc = new LoyalCustomer("Bob", "bob@example.com", 0.15); // 15% discount
        lc.addPurchase(200);
        double discountedPrice = lc.applyDiscount(200);
        lc.addPurchase(discountedPrice);  // adding discounted purchase to history
        lc.displayCustomerInfo();
    }
}
