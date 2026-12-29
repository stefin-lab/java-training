import java.util.Scanner;
public class excpeptionusingmethod {
    static void checkage(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Not eligible");
        }
        System.out.println("Eligible of registeration");
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter age: ");
            int age = sc.nextInt();
            checkage(age);
        } catch (Exception e) {
            System.out.println("Error");
        }
    }
}
