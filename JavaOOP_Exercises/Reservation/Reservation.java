package Reservation;

import java.time.LocalDate;

public class Reservation {
    private String reservationId;
    private String customerName;
    private LocalDate reservationDate;

    public Reservation(String reservationId, String customerName, LocalDate reservationDate) {
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.reservationDate = reservationDate;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void displayReservationDetails() {
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Reservation Date: " + reservationDate);
    }

    // Placeholder for status check
    public void checkStatus() {
        System.out.println("Reservation status: Confirmed");
    }

    // Placeholder for modification (to be overridden)
    public void modifyReservation(String newName, LocalDate newDate) {
        this.customerName = newName;
        this.reservationDate = newDate;
        System.out.println("Reservation updated.");
    }
}
