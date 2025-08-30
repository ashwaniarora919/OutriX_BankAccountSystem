import java.util.Scanner;

class BankAccount {
    private String accountHolder;  // Name of the account holder
    private double balance;        // Current balance in the account

    // Constructor to open a new account
    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;

        // Make sure the initial balance is not negative
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("❌ Initial balance cannot be negative. Balance set to 0.");
            this.balance = 0;
        }
    }

    // Show the balance to the user
    public void checkBalance() {
        System.out.println("💰 Current balance: ₹" + balance);
    }

    // Add money to the account
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ ₹" + amount + " deposited successfully.");
        } else {
            System.out.println("❌ Deposit amount must be greater than 0.");
        }
    }

    // Withdraw money from the account
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdrawal amount must be greater than 0.");
        } else if (amount > balance) {
            System.out.println("❌ Insufficient funds. Transaction cancelled.");
        } else {
            balance -= amount;
            System.out.println("✅ ₹" + amount + " withdrawn successfully.");
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Create a bank account
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial deposit amount: ");
        double initialBalance = 0;

        try {
            initialBalance = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount. Balance set to 0.");
        }

        BankAccount account = new BankAccount(name, initialBalance);

        // Step 2: Show menu repeatedly until user exits
        int choice = 0;
        do {
            System.out.println("\n Banking Menu ");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Make sure menu choice is a number
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
                continue;
            }

            // Step 3: Perform actions based on user choice
            switch (choice) {
                case 1:
                    account.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    try {
                        double depositAmount = Double.parseDouble(sc.nextLine());
                        account.deposit(depositAmount);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid deposit amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    try {
                        double withdrawAmount = Double.parseDouble(sc.nextLine());
                        account.withdraw(withdrawAmount);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid withdrawal amount.");
                    }
                    break;

                case 4:
                    System.out.println("👋 Thank you for banking with us!");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        } while (choice != 4);  // Keep running until user selects Exit
        sc.close(); // close scanner
    }
}