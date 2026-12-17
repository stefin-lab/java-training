import java.util.Scanner;

public class Student {
    String studentName;
    int rollNumber;
    double mark;

    void displayDetails() {
        System.out.println("Student name: " + studentName);
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Mark: " + mark);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student student = new Student();

        System.out.print("Enter student name: ");
        student.studentName = scanner.nextLine();
        System.out.print("Enter roll number: ");
        student.rollNumber = scanner.nextInt();
        System.out.print("Enter mark: ");
        student.mark = scanner.nextDouble();

        student.displayDetails();
        scanner.close();
    }
}
