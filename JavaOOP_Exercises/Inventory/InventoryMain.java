package Inventory;

public class InventoryMain {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();

        // Add some products
        inventory.addProduct(new Product("P001", "Laptop", 10));
        inventory.addProduct(new Product("P002", "Mouse", 3));
        inventory.addProduct(new Product("P003", "Keyboard", 7));
        inventory.addProduct(new Product("P004", "Monitor", 2));

        // Display all products
        inventory.displayInventory();

        // Check for low inventory with threshold 5
        inventory.checkLowInventory(5);

        // Remove a product
        inventory.removeProduct("P002");

        // Try removing a product that doesn't exist
        inventory.removeProduct("P999");

        // Display updated inventory
        inventory.displayInventory();
    }
}
