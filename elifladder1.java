import java.util.Scanner;
public class elifladder1 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        System.out.println("Enter the unit:");
        int unit = sc.nextInt();
        double bill;
        if(unit<=100){
            bill = unit*1.5;
            System.out.println("bill: " + bill);
        } else if( unit<=200){
            bill = unit*2.5;
            System.out.println(" bill: " + bill);
        } else if( unit<=300){
            bill = unit*4;
            System.out.println("bill: " + bill);
        } else {
            bill = unit*5;
            System.out.println(" bill:" + bill);
        }
        }
    }
}
