class Customer {
    private static int totalProducts = 0;
    private final int customerId;
    private final String name;
    private int cartProducts;

    Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.cartProducts = 0;
    }

    void addProducts(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Product count cannot be negative");
        }
        cartProducts += count;
        totalProducts += count;
    }

    void display() {
        System.out.println("Customer ID: " + customerId + " | Name: " + name
                + " | Cart Products: " + cartProducts);
    }

    static int getTotalProducts() {
        return totalProducts;
    }
}

public class Q05_OnlineShoppingCart {
    public static void main(String[] args) {
        Customer c1 = new Customer(1, "Arun");
        Customer c2 = new Customer(2, "Priya");
        Customer c3 = new Customer(3, "Kavin");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.display();
        c2.display();
        c3.display();

        System.out.println("Total Products in All Carts: " + Customer.getTotalProducts());
    }
}
