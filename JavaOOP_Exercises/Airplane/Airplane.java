package Airplane;

import java.time.LocalTime;

public class Airplane {
    private String flightNumber;
    private String destination;
    private LocalTime departureTime;

    // Constructor
    public Airplane(String flightNumber, String destination, LocalTime departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
    }

    // Check if the flight has departed
    public void checkFlightStatus() {
        LocalTime currentTime = LocalTime.now();
        if (currentTime.isBefore(departureTime)) {
            System.out.println("Flight " + flightNumber + " is ON TIME. Departs at " + departureTime);
        } else {
            System.out.println("Flight " + flightNumber + " has ALREADY DEPARTED.");
        }
    }

    // Delay the flight by a number of minutes
    public void delayFlight(int minutes) {
        departureTime = departureTime.plusMinutes(minutes);
        System.out.println("Flight " + flightNumber + " delayed by " + minutes + " minutes. New departure time: " + departureTime);
    }

    // Display flight information
    public void displayFlightInfo() {
        System.out.println("\nFlight Number: " + flightNumber);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Time: " + departureTime);
    }
}
