
import java.util.Scanner;

class Series {

    int x, n;

    Series() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x value: ");
        x = sc.nextInt();

        System.out.print("Enter n value: ");
        n = sc.nextInt();
    }

    void display() {
        for (int i = 1; i <= n; i++) {
           
            System.out.print((int)Math.pow(x, i) + " ");
        }
    }
-
    public static void main(String[] args) {
        Series obj = new Series();
        obj.display();
    }
}
