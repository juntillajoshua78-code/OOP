package Flight;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TravelService {
    private List<Flight> flights;
    private List<Hotel> hotels;
    private List<Reservation> reservations;

    public TravelService() {
        flights = new ArrayList<>();
        hotels = new ArrayList<>();
        reservations = new ArrayList<>();

        // Sample data
        flights.add(new Flight("AA101", "New York", "Los Angeles", "2025-11-01"));
        flights.add(new Flight("BA202", "London", "Paris", "2025-11-02"));
        flights.add(new Flight("CA303", "Beijing", "Shanghai", "2025-11-03"));

        hotels.add(new Hotel("Grand Hotel", "Los Angeles", 5));
        hotels.add(new Hotel("City Inn", "Paris", 3));
        hotels.add(new Hotel("Ocean View", "Shanghai", 0)); // full
    }

    // Search flights by origin, destination, and date
    public List<Flight> searchFlights(String origin, String destination, String date) {
        List<Flight> results = new ArrayList<>();
        for (Flight flight : flights) {
            if (flight.getOrigin().equalsIgnoreCase(origin)
                    && flight.getDestination().equalsIgnoreCase(destination)
                    && flight.getDate().equals(date)) {
                results.add(flight);
            }
        }
        return results;
    }

    // Search hotels by city
    public List<Hotel> searchHotels(String city) {
        List<Hotel> results = new ArrayList<>();
        for (Hotel hotel : hotels) {
            if (hotel.getCity().equalsIgnoreCase(city) && hotel.getRoomsAvailable() > 0) {
                results.add(hotel);
            }
        }
        return results;
    }

    // Book a flight reservation
    public String bookFlightReservation(String customerName, Flight flight) {
        String reservationId = UUID.randomUUID().toString();
        String details = "Flight: " + flight.toString();
        Reservation reservation = new Reservation(reservationId, customerName, details);
        reservations.add(reservation);
        return reservationId;
    }

    // Book a hotel reservation
    public String bookHotelReservation(String customerName, Hotel hotel) {
        if (hotel.getRoomsAvailable() <= 0) {
            return null; // no rooms available
        }
        hotel.bookRoom();
        String reservationId = UUID.randomUUID().toString();
        String details = "Hotel: " + hotel.toString();
        Reservation reservation = new Reservation(reservationId, customerName, details);
        reservations.add(reservation);
        return reservationId;
    }

    // Cancel a reservation by ID
    public boolean cancelReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId().equals(reservationId)) {
                // If hotel reservation, free room
                if (reservation.getDetails().startsWith("Hotel:")) {
                    String hotelName = reservation.getDetails().split(": ")[1].split(" in ")[0];
                    for (Hotel hotel : hotels) {
                        if (hotel.getName().equalsIgnoreCase(hotelName)) {
                            hotel.cancelRoom();
                            break;
                        }
                    }
                }
                reservations.remove(reservation);
                return true;
            }
        }
        return false; // reservation not found
    }

    // Display all reservations
    public void displayReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }
}
