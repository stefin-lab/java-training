
import java.util.Scanner;

public class practice5 {
    static class BankAccount {
        private String accountHolder;
        private int accountNumber;
        private double balance;

        public BankAccount(String accountHolder, int accountNumber, double balance) {
            this.accountHolder = accountHolder;
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Amount deposited: " + amount);
            } else {
                System.out.println("Deposit amount must be positive.");
            }
        }

        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Withdrawal amount must be positive.");
            } else if (amount > balance) {
                System.out.println("Insufficient balance.");
            } else {
                balance -= amount;
                System.out.println("Amount withdrawn: " + amount);
            }
        }

        public double getBalance() {
            return balance;
        }

        public void displayAccountDetails() {
            System.out.println("Account holder: " + accountHolder);
            System.out.println("Account number: " + accountNumber);
            System.out.println("Balance: " + balance);
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter account holder name: ");
            String name = scanner.nextLine();

            System.out.print("Enter account number: ");
            int accountNumber = scanner.nextInt();

            BankAccount account = new BankAccount(name, accountNumber, 1000);

            System.out.print("Enter deposit amount: ");
            account.deposit(scanner.nextDouble());

            System.out.print("Enter withdrawal amount: ");
            account.withdraw(scanner.nextDouble());

            System.out.println("\nAccount details:");
            account.displayAccountDetails();
        }
    }
}
