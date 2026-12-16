public class StringBuilderMethods {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" Java");
        System.out.println( sb);
        sb.insert(5, " World");
        System.out.println( sb);
        sb.replace(6, 11, "Awesome");
        System.out.println( sb);
        sb.delete(6, 14); 
        System.out.println(sb);
        sb.deleteCharAt(0); 
        System.out.println( sb);
        sb.reverse();
        System.out.println(sb);
        sb.reverse(); 
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        System.out.println(sb.charAt(1));
        sb.setCharAt(0, 'h');
        System.out.println(sb);
        System.out.println(sb.substring(5));
        String finalStr = sb.toString();
        System.out.println(finalStr);
    }
}
    