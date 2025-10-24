package Employee;

public class EmployeeMain {
    public static void main(String[] args) {
        // Create an employee
        Employee emp = new Employee("Joshua Juntilla", "Software Engineer", 175000);

        System.out.println("Employee Details:");
        emp.displayInfo();

        // Calculate raise
        double newSalary = emp.calculateRaise(0.1); // 10% raise
        System.out.printf("%nAfter 10%% raise, new salary would be: $%.2f%n", newSalary);

        // Update salary
        emp.updateSalary(newSalary);
        System.out.println("\nUpdated Employee Details:");
        emp.displayInfo();
    }
}
