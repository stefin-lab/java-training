import java.util.Arrays;

public class arrayadd {
    public static void main(String[] args) {
        int[] arr = Arrays.copyOf(new int[]{10, 20, 30, 40, 50}, 10);
        int n = 5;
        int val = 60;
        if (n < arr.length) {
            arr[n] = val;
            n++;
        } else {
            System.out.println("Array is full");
        }
        for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
    }
}
