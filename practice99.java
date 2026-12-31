import java.util.*;

public class practice99 {
    public static void main(String[] args) {
        HashSet<String> courses = new HashSet<>();
        courses.add("Java");
        courses.add("Python");
        courses.add("SQL");
        System.out.println("Has Java? " + courses.contains("Java"));
        courses.remove("SQL");
        System.out.println("Courses: " + courses);
        System.out.println("Total courses: " + courses.size());
    }
}