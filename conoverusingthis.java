public class conoverusingthis {
    String name;
    int age;
    conoverusingthis() {
        this("Unknown");
    }
    conoverusingthis(String name) {
        this(name, 0);
    }
    conoverusingthis(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void displayDetails() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    public static void main(String[] args) {
        conoverusingthis student1 = new conoverusingthis();
        conoverusingthis student2 = new conoverusingthis("Abisha");
        conoverusingthis student3 = new conoverusingthis("Shahin", 20);
        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
    }
}   