import java.util.Scanner;
class Shape {
    double calculateArea() {
        return 0;
    }
}
class Circle extends Shape {
    double r;
    Circle(double r) {
        this.r = r;}
    @Override
    double calculateArea() {
        return 3.14 * r * r;
    }
}
class Rectangle extends Shape {
    double l, b;
    Rectangle(double l, double b) {
        this.l = l;
        this.b = b;}
    @Override
    double calculateArea() {     
        return l * b;
    }
}
class Triangle extends Shape {
    double b, h;
    Triangle(double b, double h) {
        this.b = b;
        this.h = h;}
    @Override
    double calculateArea() {
        return 0.5 * b * h;
    }
}
public class area {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double r = sc.nextDouble();
            double b = sc.nextDouble();
            double base = sc.nextDouble();
            double h = sc.nextDouble();
            Shape s;
            s = new Circle(r);
            double a1 = s.calculateArea();
            s = new Rectangle(sc.nextDouble(), b);
            double a2 = s.calculateArea();
            s = new Triangle(base, h);
            double a3 = s.calculateArea();
            System.out.println("Circle Area: " + a1);
            System.out.println("Rectangle Area: " + a2);
            System.out.println("Triangle Area: " + a3);
            if (a1 > a2 && a1 > a3)
                System.out.println("Largest Area: Circle");
            else if (a2 > a1 && a2 > a3)
                System.out.println("Largest Area: Rectangle");
            else if (a3 > a1 && a3 > a2)
                System.out.println("Largest Area: Triangle");
            else
                System.out.println("Two or more shapes have equal largest area");
        }
    }
}