package Reservation;

import java.time.LocalDate;

public class ResortReservation extends Reservation {
    private int roomNumber;

    public ResortReservation(String reservationId, String customerName, LocalDate reservationDate, int roomNumber) {
        super(reservationId, customerName, reservationDate);
        this.roomNumber = roomNumber;
    }

    public void displayReservationDetails() {
        super.displayReservationDetails();
        System.out.println("Room Number: " + roomNumber);
    }

    @Override
    public void checkStatus() {
        System.out.println("Resort reservation for Room " + roomNumber + " is confirmed.");
    }

    public void modifyReservation(String newName, LocalDate newDate, int newRoomNumber) {
        super.modifyReservation(newName, newDate);
        this.roomNumber = newRoomNumber;
        System.out.println("Room number updated to " + newRoomNumber);
    }
}
