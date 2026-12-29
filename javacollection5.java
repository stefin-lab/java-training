import java.util.*;

public class javacollection5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] numbers = input.split(" ");

        List<Integer> validNumbers = new ArrayList<>();
        boolean hashInvalidinputs = false;

        for (String num : numbers) {
            try {
                validNumbers.add(Integer.parseInt(num));
            } catch (NumberFormatException e) {
                hashInvalidinputs = true;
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
        sc.close();
    }
}
