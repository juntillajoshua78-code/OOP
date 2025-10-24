package Employee1;

import java.time.LocalDate;
import java.time.Period;

public class Employee {
    private String name;
    private double salary;
    private LocalDate hireDate;

    // Constructor
    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Method to calculate years of service
    public int calculateYearsOfService() {
        LocalDate today = LocalDate.now();
        Period period = Period.between(hireDate, today);
        return period.getYears();
    }

    // Display employee info
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.printf("Salary: $%.2f\n", salary);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Years of Service: " + calculateYearsOfService());
    }
}
