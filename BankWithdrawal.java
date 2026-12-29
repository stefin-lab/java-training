import java.util.Scanner;
class InvalidBankException extends Exception {
    InvalidBankException(String message) {
        super(message);
    }
}
public class BankWithdrawal {
    public static void main(String[] args) throws InvalidBankException {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter balance: ");
            double balance = sc.nextDouble();
            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();
            if (amount <= 0 || amount > balance) {
                throw new InvalidBankException("Invalid withdrawal amount.");
            }
            System.out.println("Remaining balance: " + (balance - amount));
        }
    }  
}