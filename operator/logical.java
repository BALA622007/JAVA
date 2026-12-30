public class logical {
    public static void main(String[] args) {
        char a = 'A';
        char b = 'B';
        

        System.out.println(a == b && b == a);
        System.out.println(a <= b || b == a);
        System.out.println(!(a == b));
    }
}