
class Employee {

    double salary = 30000;

    void calculateBonus() {
        System.out.println("Employee Bonus = " + (salary * 0.10));
    }
}

class Manager extends Employee {

    @Override
    void calculateBonus() {
        System.out.println("Manager Bonus = " + (salary * 0.20));
    }
}

public class overriding {

    public static void main(String[] args) {

        Employee e;

        e = new Employee();
        e.calculateBonus();

        e = new Manager();
        e.calculateBonus();
    }
}
