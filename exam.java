
class Student {

    void calculateTotal(int a, int b) {
        int total = a + b;
        System.out.println("Total = " + total);
    }

    void calculateTotal(int a, int b, int c) {
        int total = a + b + c;
        double average = total / 3.0;

        System.out.println("Total = " + total);
        System.out.println("Average = " + average);
    }
}

public class exam {

    /**
     * @param args
     */
    public static void main(String[] args) {

        final Student s = new Student();

        s.calculateTotal(80, 90);

        s.calculateTotal(80, 90, 70);
    }
}
