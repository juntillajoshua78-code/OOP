package Restaurant;

public class RestaurantMain {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        // Add menu items
        restaurant.addMenuItem("Burger", 5.99);
        restaurant.addMenuItem("Pizza", 8.99);
        restaurant.addMenuItem("Salad", 4.50);

        // Display menu
        restaurant.displayMenu();

        // Remove an item
        restaurant.removeMenuItem("Pizza");
        restaurant.removeMenuItem("Sushi"); // not found

        // Display menu again
        restaurant.displayMenu();

        // Add ratings
        restaurant.addRating(4.5);
        restaurant.addRating(5.0);
        restaurant.addRating(3.0);
        restaurant.addRating(6.0); // invalid

        // Show average rating
        System.out.printf("Average rating: %.2f%n", restaurant.getAverageRating());
    }
}
