import java.io.IOException;

class BankAccount {
    protected int accountNumber;
    protected double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public double withdraw(double amount) throws IOException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance) {
            System.out.println("Withdrawal rejected: Insufficient balance.");
            return balance;
        }
        balance -= amount;
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= 0 || balance - amount < 5000) {
            System.out.println("Savings withdrawal rejected: Minimum balance of Rs. 5000 required.");
            return balance;
        }
        balance -= amount;
        return balance;
    }
}

class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 50000;

    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= 0 || balance - amount < -OVERDRAFT_LIMIT) {
            System.out.println("Current account withdrawal rejected: Overdraft limit exceeded.");
            return balance;
        }
        balance -= amount;
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {
    private static final double EXTRA_WITHDRAWAL = 2000;

    SeniorCitizenAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= 0 || amount > balance + EXTRA_WITHDRAWAL) {
            System.out.println("Senior citizen withdrawal rejected: Additional limit exceeded.");
            return balance;
        }
        balance -= amount;
        return balance;
    }
}

public class Q02_BankAccountOverriding {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount(2001, 20000),
            new CurrentAccount(2002, 10000),
            new SeniorCitizenAccount(2003, 15000)
        };
        double[] amounts = { 12000, 40000, 16000 };

        for (int i = 0; i < accounts.length; i++) {
            System.out.println("Account " + (i + 1) + " remaining balance: Rs. "
                    + accounts[i].withdraw(amounts[i]));
        }

        System.out.println("\\nOverriding rules:");
        System.out.println("double return type cannot be changed to int.");
        System.out.println("IOException may be omitted or narrowed; Exception is broader and invalid.");
        System.out.println("protected may be widened to public.");
        System.out.println("Changing double parameter to int is overloading, not overriding.");
    }
}
