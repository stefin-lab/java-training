public class abstractionemp {

    public static void main(String[] args) {
        Employee employee = new FullTimeEmployee(
                101, "Stefin", "Developer", 50000);

        employee.displayDetails();
        System.out.println("Monthly Salary: " + employee.calculateSalary());
    }
}

abstract class Employee {

    private int employeeId;
    private final String name;
    private final String department;

    public Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

class FullTimeEmployee extends Employee {

    private final double monthlySalary;

    public FullTimeEmployee(int employeeId, String name,
                            String department, double monthlySalary) {
        super(employeeId, name, department);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}
