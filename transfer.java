
import java.util.Scanner;

class FundTransfer {

    
    void transfer(long accountNumber, double amount) {
        System.out.println("\n--- NEFT Transfer ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Transfer Amount: Rs." + amount);
        System.out.println("Transaction Fee: Rs.0");
        System.out.println("NEFT Transfer Successful!");
    }

    
    void transfer(String upiId, double amount) {
        System.out.println("\n--- UPI Transfer ---");

        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected!");
            System.out.println("Maximum limit is Rs.1,00,000");
        } else {
            System.out.println("UPI ID: " + upiId);
            System.out.println("Transfer Amount: Rs." + amount);
            System.out.println("UPI Transfer Successful!");
        }
    }

    
    void transfer(long accountNumber, double amount, boolean isImmediate) {
        System.out.println("\n--- IMPS / NEFT Transfer ---");

        if (isImmediate) {
            double gst = 5 * 0.18;
            double totalCharges = 5 + gst;
            double totalAmount = amount + totalCharges;

            System.out.println("Transfer Type: IMPS");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transfer Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs.5");
            System.out.println("GST (18%): Rs." + gst);
            System.out.println("Total Deduction: Rs." + totalAmount);
            System.out.println("IMPS Transfer Successful!");
        } else { 
            transfer(accountNumber, amount);
        }
    }

   
    void transfer(String mobileNumber, int amount) {
        System.out.println("\n--- Mobile Wallet Transfer ---");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Transfer Amount: Rs." + amount);
        System.out.println("Mobile Wallet Transfer Successful!");
    }

    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FundTransfer obj = new FundTransfer();

        System.out.println("1. NEFT Transfer");
        System.out.println("2. UPI Transfer");
        System.out.println("3. IMPS / NEFT Transfer");
        System.out.println("4. Mobile Wallet Transfer");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter Account Number: ");
                long acc1 = sc.nextLong();

                System.out.print("Enter Amount: ");
                double amt1 = sc.nextDouble();

                obj.transfer(acc1, amt1);
                break;

            case 2:
                sc.nextLine();

                System.out.print("Enter UPI ID: ");
                String upi = sc.nextLine();

                System.out.print("Enter Amount: ");
                double amt2 = sc.nextDouble();

                obj.transfer(upi, amt2);
                break;

            case 3:
                System.out.print("Enter Account Number: ");
                long acc2 = sc.nextLong();

                System.out.print("Enter Amount: ");
                double amt3 = sc.nextDouble();

                System.out.print("Immediate Transfer? (true/false): ");
                boolean immediate = sc.nextBoolean();

                obj.transfer(acc2, amt3, immediate);
                break;

            case 4:
                sc.nextLine();

                System.out.print("Enter Mobile Number: ");
                String mobile = sc.nextLine();

                System.out.print("Enter Amount: ");
                int amt4 = sc.nextInt();

                obj.transfer(mobile, amt4);
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
