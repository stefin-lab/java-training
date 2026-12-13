import java.util.Arrays;

public class ArrayInsert {
    public static void main(String[] args) {
        int[] arr = Arrays.copyOf(new int[]{10, 20, 30, 40, 50}, 10);
        int n = 5;
        int pos = 2, val = 25;
        if (n < arr.length && pos >= 0 && pos <= n) {
            for (int i = n; i > pos; i--) {
                arr[i] = arr[i - 1];
            }
            arr[pos] = val;
            n++;
        } else {
            System.out.println("Insertion not possible");
        }
        for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
    }
}