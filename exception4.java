import java.util.InputMismatchException;
import java.util.Scanner;

public class exception4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter Employee Name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                throw new IllegalArgumentException("Employee name cannot be empty.");
            }
            double basicSalary = 0;
            double bonus = 0;
            try {
                System.out.print("Enter Basic Salary: ");
                basicSalary = scanner.nextDouble();
                System.out.print("Enter Bonus: ");
                bonus = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Inner Catch Error: Invalid numeric input. Please enter numbers only.");
                return; 
            }
            if (basicSalary <= 0 || bonus < 0) {
                throw new IllegalArgumentException("Basic salary must be greater than 0 and bonus cannot be negative.");
            }
            double finalSalary = basicSalary + bonus;
            System.out.println("\n(*-_-*)--- Salary Details ---(*-_-*)");
            System.out.println("Employee Name: " + name);
            System.out.println("Final Salary: " + finalSalary);
        } catch (IllegalArgumentException e) {
            System.out.println("Outer Catch Error: " + e.getMessage());
        } finally { 
            scanner.close();
        }
    }
}
           