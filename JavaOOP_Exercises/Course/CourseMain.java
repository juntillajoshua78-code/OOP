package Course;

public class CourseMain {
    public static void main(String[] args) {
        Course c1 = new Course("Data Structures", "Dr. Smith", 4);
        c1.displayDetails();

        System.out.println();

        OnlineCourse oc = new OnlineCourse("Java Programming", "Prof. Johnson", 3, "Udemy", 45);
        oc.displayDetails();
        System.out.println("Eligible for certificate? " + (oc.isEligibleForCertificate() ? "Yes" : "No"));
    }
}
