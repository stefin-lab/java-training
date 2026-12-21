import java.util.Scanner;
public class practice8 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the amount:");
            int amount = sc.nextInt();
            if(amount>=5000){
                System.out.println("Enter your membership type:");
                String membership = sc.next();
                if(membership.equals("premium")){
                    double discount = amount * 0.2;
                    System.out.println("You get 20% discount");
                    System.out.println("The amount after discount is:" + (amount - discount));
                } else if(membership.equals("regular")){
                    double discount = amount * 0.1;
                    System.out.println("You get 10% discount");
                    System.out.println("The amount after discount is:" + (amount - discount));
                }
            } else if(amount>2000&&amount<5000){
                double discount = amount * 0.05;
                System.out.println("You are eligible for 5% discount");
                System.out.println("The amount after discount is:" + (amount - discount));
            } else {
                System.out.println("No discount available");
            }
        }
    }
}
 