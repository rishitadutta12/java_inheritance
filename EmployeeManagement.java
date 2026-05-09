// Employee Management System using Inheritance

class Employee {
    int employeeId;
    String name;

    // Constructor
    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    // Method to display details
    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
    }
}

// FullTimeEmployee subclass
class FullTimeEmployee extends Employee {
    double monthlySalary;

    // Constructor
    FullTimeEmployee(int employeeId, String name, double monthlySalary) {
        super(employeeId, name);
        this.monthlySalary = monthlySalary;
    }

    // Method to calculate salary
    void calculateSalary() {
        System.out.println("Monthly Salary: " + monthlySalary);
    }
}

// PartTimeEmployee subclass
class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    // Constructor
    PartTimeEmployee(int employeeId, String name, int hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // Method to calculate salary
    void calculateSalary() {
        double salary = hoursWorked * hourlyRate;
        System.out.println("Part-Time Salary: " + salary);
    }
}

// Main class
public class EmployeeManagement {

    public static void main(String[] args) {

        // Object of FullTimeEmployee
        FullTimeEmployee f1 = new FullTimeEmployee(101, "Rahul", 50000);

        // Object of PartTimeEmployee
        PartTimeEmployee p1 = new PartTimeEmployee(102, "Ananya", 5, 500);

        // Display Full Time Employee Details
        System.out.println("Full Time Employee Details:");
        f1.displayDetails();
        f1.calculateSalary();

        System.out.println();

        // Display Part Time Employee Details
        System.out.println("Part Time Employee Details:");
        p1.displayDetails();
        p1.calculateSalary();
    }
}