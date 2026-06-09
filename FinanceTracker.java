import java.util.Scanner;

public class FinanceTracker {
    public static void main(String[] args) {

        String ownerName = "Your Full Name";
        String currency = "GHS";
        double balance = 0.0;
        int deposits = 0;
        int withdrawals = 0;

        System.out.println("==============================================");
        System.out.println("  Personal Finance Tracker");
        System.out.println("  Owner    : " + ownerName);
        System.out.println("  Currency : " + currency);
        System.out.println("==============================================");

        Scanner input = new Scanner(System.in);

        System.out.print("Enter opening balance (" + currency + "): ");
        balance = input.nextDouble();

        double openingBalance = balance;
        System.out.printf("Opening balance set: %s %.2f%n", currency, balance);

        // Menu Loop (Task 5)
        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = input.nextDouble();
                    if (depositAmount > 0) {
                        balance += depositAmount;
                        deposits++;
                        System.out.printf("Deposit successful. +%s %.2f%n", currency, depositAmount);
                    } else {
                        System.out.println("Invalid amount.  Deposit rejected.");
                    }
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawalAmount = input.nextDouble();
                    if (withdrawalAmount <= 0) {
                        System.out.println("Invalid amount.  Withdrawal rejected.");
                    } else if (withdrawalAmount > balance) {
                        System.out.println("Insufficient funds. Withdrawal rejected.");
                    } else {
                        balance -= withdrawalAmount;
                        withdrawals++;
                        System.out.printf("Withdrawal successful. -%s %.2f%n", currency, withdrawalAmount);
                    }
                    break;

                case 3:
                    System.out.printf("Current balance: %s %.2f%n", currency, balance);
                    break;

                case 4:

                    double net = balance - openingBalance;

                    System.out.println("\n==============================================");
                    System.out.println("  SESSION SUMMARY");
                    System.out.println("==============================================");
                    System.out.printf("  Owner           : %s%n", ownerName);
                    System.out.printf("  Opening Balance : %s %.2f%n", currency, openingBalance);
                    System.out.printf("  Closing Balance : %s %.2f%n", currency, balance);

                    if (net >= 0) {
                        System.out.printf("  Net Change      : +%s %.2f%n", currency, net);
                    } else {

                        System.out.printf("  Net Change      : -%s %.2f%n", currency, Math.abs(net));
                    }

                    System.out.printf("  Deposits made   : %d%n", deposits);
                    System.out.printf("  Withdrawals     : %d%n", withdrawals);
                    System.out.println("==============================================");

                    System.out.println("Thank you, " + ownerName + ". Goodbye!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid option.  Try again.");
            }
        }
    }
}