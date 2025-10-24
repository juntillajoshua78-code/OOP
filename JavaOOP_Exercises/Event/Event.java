package Event;

import java.time.LocalDate;

public class Event {
    private String eventName;
    private LocalDate date;
    private String location;

    public Event(String eventName, LocalDate date, String location) {
        this.eventName = eventName;
        this.date = date;
        this.location = location;
    }

    public String getEventName() {
        return eventName;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

    // Check for conflict with another event
    public boolean isConflict(Event other) {
        return this.date.equals(other.date) && this.location.equalsIgnoreCase(other.location);
    }

    // Display basic event details
    public void displayDetails() {
        System.out.println("Event: " + eventName);
        System.out.println("Date: " + date);
        System.out.println("Location: " + location);
    }
}

