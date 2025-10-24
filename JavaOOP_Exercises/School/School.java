package School;

import java.util.ArrayList;

public class School {
    private ArrayList<String> students;
    private ArrayList<String> teachers;
    private ArrayList<String> classes;

    public School() {
        students = new ArrayList<>();
        teachers = new ArrayList<>();
        classes = new ArrayList<>();
    }

    public void addStudent(String student) {
        if (!students.contains(student)) {
            students.add(student);
            System.out.println("Added student: " + student);
        } else {
            System.out.println("Student already exists: " + student);
        }
    }

    public void removeStudent(String student) {
        if (students.remove(student)) {
            System.out.println("Removed student: " + student);
        } else {
            System.out.println("Student not found: " + student);
        }
    }

    public void addTeacher(String teacher) {
        if (!teachers.contains(teacher)) {
            teachers.add(teacher);
            System.out.println("Added teacher: " + teacher);
        } else {
            System.out.println("Teacher already exists: " + teacher);
        }
    }

    public void removeTeacher(String teacher) {
        if (teachers.remove(teacher)) {
            System.out.println("Removed teacher: " + teacher);
        } else {
            System.out.println("Teacher not found: " + teacher);
        }
    }

    public void createClass(String className) {
        if (!classes.contains(className)) {
            classes.add(className);
            System.out.println("Created class: " + className);
        } else {
            System.out.println("Class already exists: " + className);
        }
    }

    public void displayInfo() {
        System.out.println("\nSchool Info:");
        System.out.println("Students:");
        if (students.isEmpty()) {
            System.out.println("  No students enrolled.");
        } else {
            for (String s : students) {
                System.out.println("  - " + s);
            }
        }

        System.out.println("Teachers:");
        if (teachers.isEmpty()) {
            System.out.println("  No teachers added.");
        } else {
            for (String t : teachers) {
                System.out.println("  - " + t);
            }
        }

        System.out.println("Classes:");
        if (classes.isEmpty()) {
            System.out.println("  No classes created.");
        } else {
            for (String c : classes) {
                System.out.println("  - " + c);
            }
        }
    }
}
