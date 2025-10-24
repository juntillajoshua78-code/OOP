package Inventory;

import java.util.ArrayList;

public class Inventory {
    private ArrayList<Product> products;

    public Inventory() {
        products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Added: " + product);
    }

    public void removeProduct(String productId) {
        Product toRemove = null;
        for (Product product : products) {
            if (product.getProductId().equalsIgnoreCase(productId)) {
                toRemove = product;
                break;
            }
        }
        if (toRemove != null) {
            products.remove(toRemove);
            System.out.println("Removed product with ID: " + productId);
        } else {
            System.out.println("Product not found with ID: " + productId);
        }
    }

    public void checkLowInventory(int threshold) {
        System.out.println("\nProducts with quantity below " + threshold + ":");
        boolean found = false;
        for (Product product : products) {
            if (product.getQuantity() < threshold) {
                System.out.println(" - " + product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products below threshold.");
        }
    }

    public void displayInventory() {
        System.out.println("\nInventory List:");
        if (products.isEmpty()) {
            System.out.println("No products in inventory.");
        } else {
            for (Product product : products) {
                System.out.println(" - " + product);
            }
        }
    }
}
