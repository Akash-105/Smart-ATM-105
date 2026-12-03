import java.util.ArrayList;
import java.util.Scanner;

public class main {
    // Initial account details
    private static double balance = 5000.00;
    private static final int CORRECT_PIN = 1234;
    private static ArrayList<String> miniStatement = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        boolean isAuthenticated = false;

        System.out.println("=========================================");
        System.out.println("      WELCOME TO SMART ATM SIMULATOR     ");
        System.out.println("=========================================");

        // Step 1: PIN Verification (Max 3 attempts)
        while (attempts < 3) {
            System.out.print("\nEnter your 4-digit ATM PIN: ");
            int enteredPin = scanner.nextInt();

            if (enteredPin == CORRECT_PIN) {
                isAuthenticated = true;
                System.out.println("PIN Verified Successfully!");
                break;
            } else {
                attempts++;
                System.out.println("Incorrect PIN! Attempts left: " + (3 - attempts));
            }
        }

        if (!isAuthenticated) {
            System.out.println("\nCard Blocked due to 3 wrong attempts. Please contact bank.");
            scanner.close();
            return;
        }

        // Step 2: ATM Menu Loop
        int choice;
        do {
            System.out.println("\n---------------- ATM MENU ----------------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmount = scanner.nextDouble();
                    deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmount = scanner.nextDouble();
                    withdraw(withdrawAmount);
                    break;
                case 4:
                    printMiniStatement();
                    break;
                case 5:
                    System.out.println("Thank you for using Smart ATM. Have a great day!");
                    break;
                default:
                    System.out.println("Invalid option! Please choose between 1 and 5.");
            }
        } while (choice != 5);

        scanner.close();
    }

    // Method to check balance
    private static void checkBalance() {
        System.out.printf("Current Available Balance: ₹%.2f%n", balance);
    }

    // Method to deposit money
    private static void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            miniStatement.add("Deposited: +₹" + amount);
            System.out.printf("₹%.2f deposited successfully!%n", amount);
            checkBalance();
        } else {
            System.out.println("Invalid amount! Deposit must be greater than ₹0.");
        }
    }

    // Method to withdraw money
    private static void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Enter a positive value.");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance! Transaction failed.");
        } else {
            balance -= amount;
            miniStatement.add("Withdrawn: -₹" + amount);
            System.out.printf("Please collect your cash: ₹%.2f%n", amount);
            checkBalance();
        }
    }

    // Method to show transaction history
    private static void printMiniStatement() {
        System.out.println("\n------------- MINI STATEMENT -------------");
        if (miniStatement.isEmpty()) {
            System.out.println("No transactions made yet.");
        } else {
            for (String transaction : miniStatement) {
                System.out.println(transaction);
            }
        }
        checkBalance();
    }
}