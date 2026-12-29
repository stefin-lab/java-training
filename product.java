import java.util.InputMismatchException;
import java.util.Scanner;

public class product {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter product price: ");
            double price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            if (price <= 0) {
                throw new IllegalArgumentException("Price must be greater than zero!");
            }

            if (quantity < 0) {
                throw new IllegalArgumentException("Quantity cannot be negative!");
            }

            if (quantity == 0) {
                System.out.println(
                    "Please select at least one product!");
            } else {
                double total = price * quantity;
                System.out.println("Total Amount: " + total);
            }

        } catch (InputMismatchException e) {
            System.out.println("Please enter numeric values only!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}

