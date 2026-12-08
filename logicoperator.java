public class logicoperator {
    public static void main(String[] args) {
        int attendance = 80;
        boolean feepaid = true;
        System.out.println(attendance >= 75 && feepaid);
        boolean hasid = false;
        boolean haspass = true;
        System.out.println(hasid || haspass);
        boolean isAbsent = false;
        System.out.println(!isAbsent);
    }
    
}
