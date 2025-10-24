package Airplane;

import java.time.LocalTime;

public class AirplaneMain {
    public static void main(String[] args) {
        // Create a flight scheduled 1 minute from now
        LocalTime departureTime = LocalTime.now().plusMinutes(1);
        Airplane flight = new Airplane("AB123", "New York", departureTime);

        // Display flight info
        flight.displayFlightInfo();

        // Check flight status
        flight.checkFlightStatus();

        // Delay the flight by 15 minutes
        flight.delayFlight(15);

        // Re-check flight status
        flight.checkFlightStatus();
    }
}
