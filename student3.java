class student3{
    String name;
    int age;
    student3(){
        name = "ABC";
        age = 30;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args) {
        student3 s1 = new student3();
        s1.display();
    }
}