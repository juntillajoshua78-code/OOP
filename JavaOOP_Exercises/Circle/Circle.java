package Circle;

public class Circle {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Setter for radius
    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Method to calculate area
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // Method to calculate circumference
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    // Optional: display circle info
    public void displayInfo() {
        System.out.println("Radius: " + radius);
        System.out.printf("Area: %.2f%n", getArea());
        System.out.printf("Circumference: %.2f%n", getCircumference());
    }
}

