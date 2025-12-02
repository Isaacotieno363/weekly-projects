import java.util.Scanner;

public class Product {
    // i. Private attributes
    private String name;
    private double price;

    // ii. Constructor to set both attributes
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // iii. Method to apply discount
    public void applyDiscount(double percentage) {
        // Calculate discount amount and subtract from price
        double discountAmount = price * (percentage / 100);
        price = price - discountAmount;
    }

    // iv. Method to get the updated price
    public double getPrice() {
        return price;
    }

    // Getter for product name (optional, for display purposes)
    public String getName() {
        return name;
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // b.i. Create a Product object
        Product product = new Product("Laptop", 999.99);

        // Display original price
        System.out.println("Product: " + product.getName());
        System.out.println("Original Price: $" + product.getPrice());

        // b.ii. Ask user to enter discount percentage
        System.out.print("Enter discount percentage: ");
        double discountPercentage = scanner.nextDouble();

        // b.iii. Apply the discount using the method
        product.applyDiscount(discountPercentage);

        // b.iv. Display the new price of the product
        System.out.println("New price after " + discountPercentage + "% discount: $" + String.format("%.2f", product.getPrice()));

        scanner.close();
    }
}