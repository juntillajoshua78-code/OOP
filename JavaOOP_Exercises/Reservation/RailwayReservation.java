package Reservation;

import java.time.LocalDate;

public class RailwayReservation extends Reservation {
    private String seatNumber;

    public RailwayReservation(String reservationId, String customerName, LocalDate reservationDate, String seatNumber) {
        super(reservationId, customerName, reservationDate);
        this.seatNumber = seatNumber;
    }

    public void displayReservationDetails() {
        super.displayReservationDetails();
        System.out.println("Seat Number: " + seatNumber);
    }

    @Override
    public void checkStatus() {
        System.out.println("Railway reservation for Seat " + seatNumber + " is confirmed.");
    }

    public void modifyReservation(String newName, LocalDate newDate, String newSeatNumber) {
        super.modifyReservation(newName, newDate);
        this.seatNumber = newSeatNumber;
        System.out.println("Seat number updated to " + newSeatNumber);
    }
}
