import java.util.Scanner;
public class practice6 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter your number1:");
            int num1 = sc.nextInt();
            System.out.println("Enter your number2:");
            int num2 = sc.nextInt();
            if (num1 > num2) {
                System.out.println("The number1 is greater than number2");
            } else {
                System.out.println("The number2 is greater than number1");
            }
        }
    }
}
