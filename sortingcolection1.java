import java.util.*;

public class sortingcolection1 {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(70);
        marks.add(80);
        marks.add(90);
        marks.add(100);
        marks.add(60);

        Collections.sort(marks);
        System.out.print("Ascennding Order: ");
        System.out.println(marks);
        Collections.sort(marks, Collections.reverseOrder());
        System.out.print("Descennding Order: ");
        System.out.println(marks);

    }
}