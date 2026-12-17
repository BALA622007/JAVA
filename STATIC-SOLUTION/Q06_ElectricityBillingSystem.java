class Consumer {
    private static double pricePerUnit = 5.50;
    private final int consumerNumber;
    private final double unitsConsumed;

    Consumer(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber
                + " | Units: " + unitsConsumed
                + " | Bill Amount: Rs. " + calculateBill(unitsConsumed));
    }

    static void setPricePerUnit(double rate) {
        if (rate < 0) {
            throw new IllegalArgumentException("Rate cannot be negative");
        }
        pricePerUnit = rate;
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }
}

public class Q06_ElectricityBillingSystem {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(2001, 120);
        Consumer c2 = new Consumer(2002, 250);
        Consumer c3 = new Consumer(2003, 180);

        System.out.println("Before Rate Revision:");
        c1.display();
        c2.display();
        c3.display();
        System.out.println("Bill for 100 units: Rs. " + Consumer.calculateBill(100));

        Consumer.setPricePerUnit(6.25);

        System.out.println("\\nAfter Rate Revision:");
        c1.display();
        c2.display();
        c3.display();
        System.out.println("Bill for 100 units: Rs. " + Consumer.calculateBill(100));
    }
}
