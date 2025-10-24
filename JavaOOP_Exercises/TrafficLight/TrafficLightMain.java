package TrafficLight;

public class TrafficLightMain {
    public static void main(String[] args) {
        // Create a traffic light (red for 60 seconds)
        TrafficLight light = new TrafficLight("red", 60);

        System.out.println("Initial Traffic Light State:");
        light.displayInfo();

        // Check if it's red or green
        System.out.println("\nIs the light red? " + light.isRed());
        System.out.println("Is the light green? " + light.isGreen());

        // Change to green
        System.out.println("\nChanging color...");
        light.changeColor("green");
        light.setDuration(45); // new duration for green

        // Display updated state
        System.out.println("\nUpdated Traffic Light State:");
        light.displayInfo();
        System.out.println("Is the light red? " + light.isRed());
        System.out.println("Is the light green? " + light.isGreen());
    }
}
