import java.util.Scanner;

// Superclass
class BankAccount {
    double balance;

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
    }
}

// Subclass
class SavingsAccount extends BankAccount {

    // Method to add 5% interest
    public void addInterest() {
        balance += balance * 0.05;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create SavingsAccount object
        SavingsAccount account = new SavingsAccount();

        // Get deposit amount from user
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();

        // Deposit money
        account.deposit(amount);

        // Apply interest
        account.addInterest();

        // Display final balance
        System.out.printf("Final Balance after adding interest: $%.2f", account.balance);

        scanner.close();
    }
}
