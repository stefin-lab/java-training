public class Student1 {
    String studentName;
    int rollNumber;
    double mark;
    void displayDetails() {
        System.out.println("Student name: " + studentName);
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Mark: " + mark);
    }

   

    public static void main(String[] args) {
        Student1 s1 = new Student1();
        s1.studentName="abi";
        s1.rollNumber=001;
        s1.mark=30;
        s1.displayDetails();

        
    }
}