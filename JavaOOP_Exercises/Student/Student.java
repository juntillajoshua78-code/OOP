package Student;

import java.util.ArrayList;

public class Student {
    private String name;
    private String grade;
    private ArrayList<String> courses;

    // Constructor
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    // Add a course
    public void addCourse(String course) {
        if (!courses.contains(course)) {
            courses.add(course);
            System.out.println("Added course: " + course);
        } else {
            System.out.println("Course already added: " + course);
        }
    }

    // Remove a course
    public void removeCourse(String course) {
        if (courses.remove(course)) {
            System.out.println("Removed course: " + course);
        } else {
            System.out.println("Course not found: " + course);
        }
    }

    // Display student information
    public void displayStudentInfo() {
        System.out.println("\nStudent Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses Enrolled:");
        if (courses.isEmpty()) {
            System.out.println("  No courses enrolled.");
        } else {
            for (String course : courses) {
                System.out.println("  - " + course);
            }
        }
    }
}