
import java.util.Scanner;

public class Q1_Sock_Merchant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("total no of socks:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("socks colour are:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] count = new int[101];
        int pairs = 0;

        for (int i = 0; i < n; i++) {
            count[arr[i]]++;

            if (count[arr[i]] == 2) {
                pairs++;
                count[arr[i]] = 0;
            }
        }

        System.out.println("pairs = " + pairs);

        sc.close();
    }
}
