package Electronics;

public class ElectronicsProduct {
    private String productId;
    private String name;
    private double price;

    public ElectronicsProduct(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // Apply discount as a percentage (e.g., 10 for 10%)
    public void applyDiscount(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            System.out.println("Invalid discount percentage.");
            return;
        }
        double discountAmount = price * discountPercent / 100;
        price -= discountAmount;
        System.out.printf("Discount of %.2f%% applied. New price: $%.2f%n", discountPercent, price);
    }

    // Calculate final price (after discount)
    public double getFinalPrice() {
        return price;
    }

    public void displayProductInfo() {
        System.out.printf("Product ID: %s%nName: %s%nPrice: $%.2f%n", productId, name, price);
    }

    // Getters and setters (optional)
    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
