public class exception {
    public static void main(String[] args) {
        int[] number = { 10, 20, 30 };
        try {
            int result = number[3];
            System.out.println(result);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds.");
        }
    }
}
