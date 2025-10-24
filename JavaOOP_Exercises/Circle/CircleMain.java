package Circle;

public class CircleMain {
    public static void main(String[] args) {
        // Create a Circle object
        Circle circle = new Circle(4.5);

        // Display initial values
        System.out.println("Initial Circle Info:");
        circle.displayInfo();

        // Modify the radius
        circle.setRadius(6.0);

        // Display updated values
        System.out.println("\nAfter Modifying Radius:");
        circle.displayInfo();
    }
}
