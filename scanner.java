import java.util.Scanner;
public class scanner {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.print("Enter your Age: ");
            int age = sc.nextInt();

            System.out.println("Enter your salary:");
            double Salary = sc.nextDouble();

            System.out.println("Enter your marks:");
            float marks = sc.nextFloat();

            System.out.println("Enter your backlogs:");
            boolean backlogs = sc.nextBoolean();

            System.out.println(name);
            System.out.println(age);
            System.out.println(Salary);
            System.out.println(marks);
            System.out.println(backlogs);
        }
    }
}
