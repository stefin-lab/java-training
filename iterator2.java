import java.util.*;
public class iterator2 {
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("English");
        subjects.add("Mathematics");
        subjects.add("Science");
        subjects.add("History");
        subjects.add("Computer Science");
        System.out.println("Subjects in forward direction:");
        ListIterator<String> iterator = subjects.listIterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("Subjects in backward direction:");
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}
