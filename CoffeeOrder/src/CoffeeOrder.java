public class CoffeeOrder {
    // i. Two attributes
    private String size;
    private double price;

    // ii. Constructor that sets both attributes
    public CoffeeOrder(String size, double price) {
        this.size = size;
        this.price = price;
    }

    // Method to display order details
    public void displayOrder() {
        System.out.println("Size: " + size + ", Price: $" + price);
    }

    // Main method
    public static void main(String[] args) {
        // b.i. Create two CoffeeOrder objects using the constructor
        CoffeeOrder order1 = new CoffeeOrder("Large", 4.50);
        CoffeeOrder order2 = new CoffeeOrder("Medium", 3.25);

        // b.ii. Display the details of each order
        System.out.println("Order 1 Details:");
        order1.displayOrder();

        System.out.println("Order 2 Details:");
        order2.displayOrder();
    }
}