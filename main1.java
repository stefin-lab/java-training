public class main1 {
    String name;

    // Static method
    static void displaycollage() {
        System.out.println("NGP COLLAGE");
    }

    // Instance method
    void displayname() {
        System.out.println("Student name:" + name);
    }

    public static void main(String[] args) {
        //Calling Static method
        main1.displaycollage();
        //Create object
        main1 student = new main1();
        student.displayname();
    }
}
