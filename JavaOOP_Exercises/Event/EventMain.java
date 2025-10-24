package Event;

import java.time.LocalDate;
import java.util.Arrays;

public class EventMain {

    public static void main(String[] args) {
        final Seminar seminar = new Seminar(
                "AI Conference",
                LocalDate.of(2025, 11, 5),
                "City Hall",
                5
        );

        MusicalPerformance concert = new MusicalPerformance(
                "Jazz Night",
                LocalDate.of(2025, 11, 5),
                "City Hall",
                Arrays.asList("Ella Fitzgerald", "Miles Davis")
        );

        System.out.println("== Seminar Details ==");
        seminar.displayDetails();

        System.out.println("\n== Musical Performance Details ==");
        concert.displayDetails();

        System.out.println("\n== Conflict Check ==");
        if (seminar.isConflict(concert)) {
            System.out.println("⚠️ Conflict: Both events are scheduled at the same place and date.");
        } else {
            System.out.println("✅ No conflict between events.");
        }
    }
}
