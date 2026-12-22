public class program {
    private int salary = 30000;
    int age = 20;
    protected String dept = "IT";
    public String name = "Stefin surya";

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + dept);
        System.out.println("Salary: " + getSalary());
    }

    public static void main(String[] args) {
        program employee = new program();
        employee.displayDetails();

        employee.setSalary(35000);
        System.out.println("Updated salary: " + employee.getSalary());
    }
}
