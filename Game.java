import java.util.Random;
import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        String[] opts = {"rock", "paper", "scissors"};

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter rock, paper, or scissors: ");
            String p = sc.nextLine().toLowerCase();
            String c = opts[new Random().nextInt(3)];
            System.out.println("Computer chose: " + c);
            if (p.equals(c))
                System.out.println("It's a tie!");
            else if ((p + c).matches("rockscissors|paperrock|scissorspaper"))
                System.out.println("You win!");
            else
                System.out.println("Computer wins!");
        }
    }
}