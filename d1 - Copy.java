
import java.util.Scanner;

public class d1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        // Convert binary strings into decimal integers
        int num1 = Integer.parseInt(a, 2);
        int num2 = Integer.parseInt(b, 2);

        // Perform addition
        int sum = num1 + num2;

        // Convert result into octal
        String octal = Integer.toOctalString(sum);

        System.out.println("Addition in Octal: " + octal);

        sc.close();
    }
}
