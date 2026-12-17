class Product {
    private static double taxPercentage;

    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System loaded. Initial tax: " + taxPercentage + "%");
    }

    private final int productId;
    private final String name;
    private final double price;

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product ID: " + productId + " | Name: " + name
                + " | Price: Rs. " + price + " | Final Price: Rs. " + calculateFinalPrice(price));
    }

    static void setTaxPercentage(double tax) {
        if (tax < 0) {
            throw new IllegalArgumentException("Tax cannot be negative");
        }
        taxPercentage = tax;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }
}

public class Q10_ProductInventoryManagement {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Keyboard", 1500);
        Product p3 = new Product(103, "Mouse", 800);

        System.out.println("Before Tax Revision:");
        p1.display();
        p2.display();
        p3.display();
        System.out.println("Final price for Rs. 1000: Rs. " + Product.calculateFinalPrice(1000));

        Product.setTaxPercentage(12.0);

        System.out.println("\\nAfter Tax Revision:");
        p1.display();
        p2.display();
        p3.display();
        System.out.println("Final price for Rs. 1000: Rs. " + Product.calculateFinalPrice(1000));
    }
}
