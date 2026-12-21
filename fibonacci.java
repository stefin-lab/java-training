import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter number of terms: ");
            int terms = scanner.nextInt();

            int first = 0;
            int second = 1;

            for (int i = 1; i <= terms; i++) {
                System.out.print(first + " ");
                int next = first + second;
                first = second;
                second = next;
            }
        }
    }
}
