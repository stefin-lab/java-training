class constructor3 {
    void add(){
        int a=10;
        int b=20;
        System.out.println(a+b);
    }
    void display(){
        System.out.println("Calling add method");
        this.add();
    }

    public static void main(String[] args){
        constructor3 c1 = new constructor3();
        c1.display();
    }
}   
