package Employee1;

import java.time.LocalDate;

public class EmployeeMain {
    public static void main(String[] args) {
        // Create an employee hired on 2018-06-15
        Employee emp = new Employee("Kim Arniego", 65000, LocalDate.of(2020, 6, 15));

        // Display employee info and years of service
        emp.displayInfo();
    }
}
