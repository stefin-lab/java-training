import java.util.Scanner;
public class ifelse {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double salary = sc.nextDouble();
            if (salary >= 10000) {
                System.out.println("money is there");
                if (salary >= 40000){
                    System.out.println("money is more");
                }
                else{
                    System.out.println("money is less");
                }
            }else{
                System.out.println("get loan");
            }
        }
        
        
    }
}

