import java.util.*;
public class iterator1 {
    public static void main(String[]args){
        ArrayList<String> Students = new ArrayList<>();
        Students.add("sanjay");
        Students.add("sheik");
        Students.add("saran");
        Students.add("stefin");
        Iterator<String> itr = Students.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("saran")){
                itr.remove();
            }
        }
        System.out.print("Updated Students List:");
        System.out.println(Students);

    }
    
}
