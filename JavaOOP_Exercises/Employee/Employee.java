package Employee;

public class Employee {
    private String name;
    private String jobTitle;
    private double salary;

    // Constructor
    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public double getSalary() {
        return salary;
    }

    // Method to calculate new salary after raise (percentage as decimal, e.g., 0.1 for 10%)
    public double calculateRaise(double raisePercentage) {
        return salary + (salary * raisePercentage);
    }

    // Method to update salary
    public void updateSalary(double newSalary) {
        this.salary = newSalary;
    }

    // Optional: display employee info
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Job Title: " + jobTitle);
        System.out.printf("Salary: $%.2f%n", salary);
    }
}
