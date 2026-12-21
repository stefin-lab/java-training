import java.util.Scanner;
public class conditionaloperator {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the mark:");
            int mark = sc.nextInt();
            String result = (mark >= 35) ? "Pass" : "Fail";
            System.out.println(result);
        }
    }
}
