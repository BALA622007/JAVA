
import java.util.Scanner;

public class Q2_avid_hiker{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int MAX = 1000000;

        int n = sc.nextInt();
        System.out.println("hikes U or D");
       
        String s = sc.next();
        
        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == 'U') {
                level++;
            }
            else if (s.charAt(i) == 'D') {
                level--;
            }

            if (level == 0 && s.charAt(i) == 'U') {
                valleys++;
            }
        }

        System.out.println(valleys);

        sc.close();
    }
}
