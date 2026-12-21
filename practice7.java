import java.util.Scanner;
public class practice7 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a year:");
            int num = sc.nextInt();
            if(num%4==0){
            System.out.println("The year is a leap year");
        } else {
            System.out.println("The year is not a leap year");
        }
    }
}
}
