import java.util.Scanner;

public class duplicatecharactersin1darray {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the number of characters: ");
            int size = scanner.nextInt();
            char[] characters = new char[size];

            System.out.println("Enter the characters:");
            for (int i = 0; i < size; i++) {
                characters[i] = scanner.next().charAt(0);
            }

            boolean[] counted = new boolean[size];
            System.out.println("Duplicate characters:");
            for (int i = 0; i < characters.length; i++) {
                if (counted[i]) {
                    continue;
                }
                int count = 1;
                for (int j = i + 1; j < characters.length; j++) {
                    if (characters[i] == characters[j]) {
                        count++;
                        counted[j] = true;
                    }
                }
                if (count > 1) {
                    System.out.println(characters[i] + " : " + count + " times");
                }
            }
        }
    }
}
