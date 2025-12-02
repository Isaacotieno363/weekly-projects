public class calculateTotalCost {

    // Method to calculate total cost
    public static double calculateTotalCost(double accommodationCost, double mealCost, double activityCost) {
        return accommodationCost + mealCost + activityCost;
    }

    public static void main(String[] args) {

        // Sample data
        double accommodation = 850.50;
        double meals = 400.25;
        double activities = 200.00;

        // Call method
        double totalCost = calculateTotalCost(accommodation, meals, activities);

        // Display result
        System.out.println("Total Vacation Cost: $" + totalCost);
    }
}
