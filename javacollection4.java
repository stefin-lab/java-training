import java.util.*;
public class javacollection4 {
    public static void main(String[]args){
        ArrayList<Integer> Employee = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        Employee.add(sc.nextInt());
        Employee.add(sc.nextInt());
        Employee.add(sc.nextInt());
        Employee.add(sc.nextInt());
        Employee.add(sc.nextInt());
        System.out.println("Enter 5 salaries:");
        System.out.println("Salaries:"+Employee);
        System.out.println(Employee.size());
        System.out.println(Employee.contains(25000));
        Employee.set(2,45000);
        System.out.println(Employee);
    }
}
