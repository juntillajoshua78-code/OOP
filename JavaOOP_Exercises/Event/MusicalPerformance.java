package Event;

import java.time.LocalDate;
import java.util.List;

public class MusicalPerformance extends Event {
    private List<String> performers;

    public MusicalPerformance(String eventName, LocalDate date, String location, List<String> performers) {
        super(eventName, date, location);
        this.performers = performers;
    }

    MusicalPerformance(String jazz_Night, LocalDate of, String city_Hall) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Performers: " + String.join(", ", performers));
    }
}
