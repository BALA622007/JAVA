
import java.util.Scanner;

public class Q5_Pythagorean_triplet {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter limit:");
        int limit = sc.nextInt();

        // Generate triplets using m and n
        for (int m = 2; (long)m * m + 1 <= limit; m++) {

            for (int n = 1; n < m; n++) {

                int a = m * m - n * n;

                int b = 2 * m * n;

                int c = m * m + n * n;

                if (c <= limit) {

                    System.out.println(a + " " + b + " " + c);

                }
            }
        }

        sc.close();
    }
}
