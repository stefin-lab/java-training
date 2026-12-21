public class conover {
    String name;
    int age;
    String department = "Unknown";
    conover() {
        name = "Unknown";
        age = 0;
    }
    conover(String studentName) {
        name = studentName;
        age = 0;
    }
    conover(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }
    conover(String studentName, int studentAge, String studentDepartment) {
        name = studentName;
        age = studentAge;
        department = studentDepartment;
    }
    void displayDetails() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }
    public static void main(String[] args) {
        conover student1 = new conover();
        conover student2 = new conover("Abisha");
        conover student3 = new conover("Shahin", 20);
        conover student4 = new conover("Abisheik", 21, "Computer Science");
        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
        student4.displayDetails();
    }
}