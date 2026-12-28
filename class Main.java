interface Student {
    void Study();
}

interface Employee {
    void Work();
}

class Person implements Student, Employee {
    public void Study() {
        System.out.println("Student is in higher studies");
    }

    public void Work() {
        System.out.println("Done his work");
    }
}

class Main {
    public static void main(String[] args) {
        Person obj = new Person();
        obj.Study();
        obj.Work();
    }
} 
              