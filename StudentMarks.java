public class StudentMarks {
    String name;
    int rollNumber;
    int mark;
    public StudentMarks(String name, int rollNumber, int mark) {
        setName(name);
        setRollNumber(rollNumber);
        setMark(mark);
    }
    public String getName() {
        return name;
    }
    public int getRollNumber() {
        return rollNumber;
    }
    public int getMark() {
        return mark;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }
    public void setMark(int mark) {
        if (mark >= 0 && mark <= 100) {
            this.mark = mark;
        } else {
            throw new IllegalArgumentException("Mark must be between 0 and 100.");
        }
    }
    public static void main(String[] args) {
        StudentMarks student = new StudentMarks("Abisha", 01, 1);
        System.out.println("Name: " + student.getName());
        System.out.println("Roll number: " + student.getRollNumber());
        System.out.println("Mark: " + student.getMark());
        System.out.println("Result: " + (student.getMark() >= 35 ? "Pass" : "Fail"));
    }
}