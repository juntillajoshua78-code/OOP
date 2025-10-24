package Restaurant;

import java.util.ArrayList;

public class Restaurant {
    private ArrayList<String> menuItems;
    private ArrayList<Double> prices;
    private ArrayList<Double> ratings;

    public Restaurant() {
        menuItems = new ArrayList<>();
        prices = new ArrayList<>();
        ratings = new ArrayList<>();
    }

    // Add a menu item and price
    public void addMenuItem(String item, double price) {
        if (!menuItems.contains(item)) {
            menuItems.add(item);
            prices.add(price);
            System.out.println("Added menu item: " + item + " - $" + price);
        } else {
            System.out.println("Menu item already exists: " + item);
        }
    }

    // Remove a menu item by name
    public void removeMenuItem(String item) {
        int index = menuItems.indexOf(item);
        if (index != -1) {
            menuItems.remove(index);
            prices.remove(index);
            System.out.println("Removed menu item: " + item);
        } else {
            System.out.println("Menu item not found: " + item);
        }
    }

    // Add a rating (1.0 to 5.0)
    public void addRating(double rating) {
        if (rating >= 1.0 && rating <= 5.0) {
            ratings.add(rating);
            System.out.println("Added rating: " + rating);
        } else {
            System.out.println("Rating must be between 1.0 and 5.0");
        }
    }

    // Calculate average rating
    public double getAverageRating() {
        if (ratings.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (double r : ratings) {
            sum += r;
        }
        return sum / ratings.size();
    }

    // Display the menu
    public void displayMenu() {
        System.out.println("\nMenu:");
        if (menuItems.isEmpty()) {
            System.out.println("No items on the menu.");
            return;
        }
        for (int i = 0; i < menuItems.size(); i++) {
            System.out.printf(" - %s: $%.2f%n", menuItems.get(i), prices.get(i));
        }
    }
}
