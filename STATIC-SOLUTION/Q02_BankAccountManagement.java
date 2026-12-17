class BankAccount {
    private static double annualInterestRate = 6.0;
    private final int accountNumber;
    private double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber + " | Balance: Rs. " + balance
                + " | Interest Rate: " + annualInterestRate + "%");
    }

    static void setAnnualInterestRate(double rate) {
        if (rate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative");
        }
        annualInterestRate = rate;
    }

    static double calculateInterest(double balance) {
        return balance * annualInterestRate / 100;
    }

    double calculateInterest() {
        return calculateInterest(balance);
    }
}

public class Q02_BankAccountManagement {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, 50000);
        BankAccount a2 = new BankAccount(1002, 75000);

        System.out.println("Before Rate Revision:");
        a1.display();
        a2.display();
        System.out.println("Account 1001 Interest: Rs. " + BankAccount.calculateInterest(50000));

        BankAccount.setAnnualInterestRate(7.5);

        System.out.println("\\nAfter Rate Revision:");
        a1.display();
        a2.display();
        System.out.println("Account 1001 Interest: Rs. " + BankAccount.calculateInterest(50000));
        System.out.println("Account 1002 Interest: Rs. " + a2.calculateInterest());
    }
}
