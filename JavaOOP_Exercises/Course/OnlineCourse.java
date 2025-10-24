package Course;

public class OnlineCourse extends Course {
    private String platform;
    private int duration; // in hours

    public OnlineCourse(String courseName, String instructor, int credits, String platform, int duration) {
        super(courseName, instructor, credits);
        this.platform = platform;
        this.duration = duration;
    }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Platform: " + platform);
        System.out.println("Duration: " + duration + " hours");
    }

    // Check if course is eligible for certificate
    // (for example, if duration is 40 hours or more)
    public boolean isEligibleForCertificate() {
        return duration >= 40;
    }
}
