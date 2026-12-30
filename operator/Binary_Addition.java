import java.util.Scanner;

public class Binary_Addition {
    public void add(String a, String b) {/*1010*/ /*111000*/
        int i = a.length() - 1;/*3*/
        int j = b.length() - 1;/*5*/
        int c = 0;
        int b1, b2, sum;
        String res = "";

        while (i >= 0 || j >= 0 || c != 0) {
            b1 = (i >= 0) ? a.charAt(i) - '0' : 0;
            b2 = (j >= 0) ? b.charAt(j) - '0' : 0;
            sum = b1 + b2 + c;
            int bit = sum % 2;
            c = sum / 2;
            res = bit + res;
            i--;
            j--;
        }

        System.out.println("Sum: " + res);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String a = sc.nextLine().trim();
        System.out.print("Enter second binary number: ");
        String b = sc.nextLine().trim();

        BinaryAdditionProgram obj = new BinaryAdditionProgram();
        obj.add(a, b);
        sc.close();
    }
}