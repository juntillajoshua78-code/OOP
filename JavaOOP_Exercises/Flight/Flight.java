package Flight;

class Flight {
    private String flightNumber;
    private String origin;
    private String destination;
    private String date;

    public Flight(String flightNumber, String origin, String destination, String date) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.date = date;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Flight " + flightNumber + " from " + origin + " to " + destination + " on " + date;
    }
}

class Hotel {
    private String name;
    private String city;
    private int roomsAvailable;

    public Hotel(String name, String city, int roomsAvailable) {
        this.name = name;
        this.city = city;
        this.roomsAvailable = roomsAvailable;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getRoomsAvailable() {
        return roomsAvailable;
    }

    public void bookRoom() {
        if (roomsAvailable > 0) {
            roomsAvailable--;
        }
    }

    public void cancelRoom() {
        roomsAvailable++;
    }

    @Override
    public String toString() {
        return name + " in " + city + " (Rooms available: " + roomsAvailable + ")";
    }
}

class Reservation {
    private String reservationId;
    private String customerName;
    private String details;

    public Reservation(String reservationId, String customerName, String details) {
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.details = details;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDetails() {
        return details;
    }

    @Override
    public String toString() {
        return "Reservation ID: " + reservationId + ", Customer: " + customerName + ", Details: " + details;
    }
}
