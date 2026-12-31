import java.util.*;

public class javacollection5 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            String[] numbers = input.split(" ");

            List<Integer> validNumbers = new ArrayList<>();

            for (String num : numbers) {
                try {
                    validNumbers.add(Integer.valueOf(num));
                } catch (NumberFormatException ignored) {
                    // Ignore invalid integers.
                }
            }
            if (validNumbers.isEmpty()) {
                System.out.println("No valid integers to calculate average");
            } else {
                double sum = 0;
                for (int number : validNumbers) {
                    sum += number;
                }
                double average = sum / validNumbers.size();
                System.out.println("Averag:" + average);
            }
        }
    }
}
