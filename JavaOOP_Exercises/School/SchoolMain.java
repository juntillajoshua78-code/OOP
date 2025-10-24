package School;

public class SchoolMain {
    public static void main(String[] args) {
        School school = new School();

        // Add students
        school.addStudent("Joriz");
        school.addStudent("Kim");
        school.addStudent("Dominado"); // duplicate test

        // Remove a student
        school.removeStudent("Charlie"); // not found
        school.removeStudent("Bob");

        // Add teachers
        school.addTeacher("Mrs. Tadena");
        school.addTeacher("Mr. Juntilla");

        // Remove a teacher
        school.removeTeacher("Mrs. Brown"); // not found
        school.removeTeacher("Mrs. Smith");

        // Create classes
        school.createClass("Math 101");
        school.createClass("Science 202");
        school.createClass("Math 101"); // duplicate test

        // Display all info
        school.displayInfo();
    }
}
