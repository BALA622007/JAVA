import java.util.Scanner;

public class Q7_HOD_visits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int minRank = sc.nextInt();

        int count = 0;

        for (int i = 1; i < n; i++) {

            int rank = sc.nextInt();

            if (rank < minRank) {

                minRank = rank;

                count++;
            }
        }
        System.out.println(minRank);
        System.out.println(count);

        sc.close();
    }
}