public class arrayupdate {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int n = arr.length;
        int pos = 3, newVal = 99;
        if (pos >= 0 && pos < n) {
            arr[pos] = newVal;
        } else {
            System.out.println("Invalid index");
        }
        for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
    }
}
