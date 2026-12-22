import java.util.Scanner;

public class bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000;

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter deposit amount: ");
        double dep = sc.nextDouble();
        if (dep > 0) {
            balance += dep;
            System.out.println("Amount deposited: " + dep);
        } else {
            System.out.println("Deposit amount must be positive.");
        }

        System.out.print("Enter withdrawal amount: ");
        double with = sc.nextDouble();
        if (with <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (with > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= with;
            System.out.println("Amount withdrawn: " + with);
        }

        System.out.println("\nAccount details:\nAccount holder: " + name + "\nAccount number: " + accNo + "\nBalance: " + balance);
        sc.close();
    }
}
