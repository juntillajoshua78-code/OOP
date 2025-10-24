package Student;

public class StudentMain {
    public static void main(String[] args) {
        // Create a student
        Student student = new Student("Joshua Juntilla", "2nd College");

        // Add courses
        student.addCourse("Mathematics");
        student.addCourse("Science");
        student.addCourse("History");

        // Attempt to add a duplicate course
        student.addCourse("Mathematics");

        // Display current info
        student.displayStudentInfo();

        // Remove a course
        student.removeCourse("Science");

        // Try removing a course not in the list
        student.removeCourse("Geography");

        // Display updated info
        student.displayStudentInfo();
    }
}
