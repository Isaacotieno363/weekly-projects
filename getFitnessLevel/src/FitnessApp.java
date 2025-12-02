import java.util.Scanner;
public class FitnessApp {

    // fitness level based on steps
    public static String getFitnessLevel(int steps) {
        if (steps >= 10000) {
            return "Excellent";
        } else if (steps >= 7000) {
            return "Good";
        } else if (steps >= 4000) {
            return "Average";
        } else {
            return "Poor";
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for steps
        System.out.print("Enter your steps for today: ");
        int steps = scanner.nextInt();

        String fitnessLevel = getFitnessLevel(steps);

        // Display the result
        System.out.println("Your fitness level: " + fitnessLevel);

        scanner.close();
    }
}