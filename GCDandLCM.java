public class Main {
    static int gcd(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return Math.abs(a);
    }

    static int lcm(int a, int b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs((a / gcd(a, b)) * b);
    }

    public static void main(String[] args) {
        int a = 12;
        int b = 18;

        System.out.println("GCD: " + gcd(a, b)); // 6
        System.out.println("LCM: " + lcm(a, b)); // 36
    }
}
