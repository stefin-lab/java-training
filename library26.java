import java.util.Scanner;

// Custom Exception
class BooksNotAvailableException extends Exception {
    BooksNotAvailableException(String message) {
        super(message);
    }
}

public class library26 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int availableBooks = 30;

        try {
            System.out.print("Enter number of books required: ");
            int required = sc.nextInt();

            if (required <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than zero!");
            }
            if (required > availableBooks) {
                throw new BooksNotAvailableException("Sorry! Books are not available.");
            }
            availableBooks = availableBooks - required;

            System.out.println("Books borrowed successfully!");
            System.out.println("Remaining books: " + availableBooks);

        } catch (BooksNotAvailableException e) {
            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input! Enter a number.");
        }

        sc.close();
    }
}
