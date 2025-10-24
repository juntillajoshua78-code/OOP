package TrafficLight;

public class TrafficLight {
    private String color;
    private int duration; // in seconds

    // Constructor
    public TrafficLight(String color, int duration) {
        this.color = color.toLowerCase();
        this.duration = duration;
    }

    // Method to change color
    public void changeColor(String newColor) {
        this.color = newColor.toLowerCase();
        System.out.println("Traffic light changed to: " + this.color);
    }

    // Check if the color is red
    public boolean isRed() {
        return color.equals("red");
    }

    // Check if the color is green
    public boolean isGreen() {
        return color.equals("green");
    }

    // Optional: display traffic light info
    public void displayInfo() {
        System.out.println("Current Color: " + color);
        System.out.println("Duration: " + duration + " seconds");
    }

    // Setter for duration (optional)
    public void setDuration(int duration) {
        this.duration = duration;
    }

    // Getter for color (optional)
    public String getColor() {
        return color;
    }
}
