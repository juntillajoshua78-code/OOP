package Flight;

import java.util.List;

public class TravelServiceMain {
    public static void main(String[] args) {
        TravelService service = new TravelService();

        System.out.println("Searching flights from New York to Los Angeles on 2025-11-01:");
        List<Flight> flights = service.searchFlights("New York", "Los Angeles", "2025-11-01");
        for (Flight f : flights) {
            System.out.println(" - " + f);
        }

        System.out.println("\nSearching hotels in Los Angeles:");
        List<Hotel> hotels = service.searchHotels("Los Angeles");
        for (Hotel h : hotels) {
            System.out.println(" - " + h);
        }

        // Book a flight
        if (!flights.isEmpty()) {
            String flightResId = service.bookFlightReservation("John Doe", flights.get(0));
            System.out.println("\nFlight reservation booked with ID: " + flightResId);
        }

        // Book a hotel
        if (!hotels.isEmpty()) {
            String hotelResId = service.bookHotelReservation("John Doe", hotels.get(0));
            if (hotelResId != null) {
                System.out.println("Hotel reservation booked with ID: " + hotelResId);
            } else {
                System.out.println("Hotel booking failed - no rooms available.");
            }
        }

        // Display all reservations
        System.out.println("\nCurrent reservations:");
        service.displayReservations();

        // Cancel a reservation (try cancelling the flight reservation)
        if (!flights.isEmpty()) {
            String flightResId = service.bookFlightReservation("Jane Smith", flights.get(0));
            System.out.println("\nBooked another flight reservation with ID: " + flightResId);

            System.out.println("Cancelling reservation: " + flightResId);
            boolean canceled = service.cancelReservation(flightResId);
            System.out.println("Cancellation successful? " + canceled);

            System.out.println("\nReservations after cancellation:");
            service.displayReservations();
        }
    }
}
