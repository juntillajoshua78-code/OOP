package Reservation;

import java.time.LocalDate;

public class ReservationMain {
    public static void main(String[] args) {
        ResortReservation resort = new ResortReservation("R123", "Alice", LocalDate.of(2025, 11, 15), 305);
        RailwayReservation railway = new RailwayReservation("T456", "Bob", LocalDate.of(2025, 12, 5), "B12");

        System.out.println("== Resort Reservation ==");
        resort.displayReservationDetails();
        resort.checkStatus();

        System.out.println("\n== Railway Reservation ==");
        railway.displayReservationDetails();
        railway.checkStatus();

        System.out.println("\n== Modifying Reservations ==");
        resort.modifyReservation("Alicia", LocalDate.of(2025, 11, 16), 310);
        railway.modifyReservation("Robert", LocalDate.of(2025, 12, 6), "C15");

        System.out.println("\n== Updated Reservations ==");
        resort.displayReservationDetails();
        railway.displayReservationDetails();
    }
}
