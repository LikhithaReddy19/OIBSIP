
import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner sc;
    private ArrayList<Transaction> transactions;

    // Constructor
    public ATM(Bank bank) {
        this.bank = bank;
        this.sc = new Scanner(System.in);
        this.transactions = new ArrayList<>();
    }

    // Start ATM application
    public void start() {

        System.out.println("================================");
        System.out.println("       WELCOME TO ATM");
        System.out.println("================================");

        Account account = authenticate();

        if (account == null) {
            System.out.println("Too many incorrect attempts!");
            System.out.println("Access denied. Account locked.");
            return;
        }

        System.out.println("\nWelcome, " + account.getHolderName());

        showMenu(account);
    }

    // Login authentication
    private Account authenticate() {

        int attempts = 0;

        while (attempts < 3) {

            System.out.print("\nEnter User ID: ");
            String userId = sc.nextLine();

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();

            Account account = bank.login(userId, pin);

            if (account != null) {
                System.out.println("\nLogin successful!");
                return account;
            }

            attempts++;

            System.out.println("Incorrect User ID or PIN.");
            System.out.println("Attempts remaining: " + (3 - attempts));
        }

        return null;
    }

    // Display ATM menu
    private void showMenu(Account account) {

        int choice = 0;

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Balance Enquiry");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Quit");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu option.");
                continue;
            }

            switch (choice) {

                case 1:
                    checkBalance(account);
                    break;

                case 2:
                    deposit(account);
                    break;

                case 3:
                    withdraw(account);
                    break;

                case 4:
                    transfer(account);
                    break;

                case 5:
                    showTransactions();
                    break;

                case 6:
                    System.out.println("Thank you for using our ATM!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);
    }

    // Balance enquiry
    private void checkBalance(Account account) {

        System.out.println("\nCurrent Balance: Rs. "
                + account.getBalance());
    }

    // Deposit money
    private void deposit(Account account) {

        double amount = readAmount();

        if (account.deposit(amount)) {

            transactions.add(new Transaction(
                    "Deposit", amount, "Money deposited"));

            System.out.println("Deposit successful!");
            checkBalance(account);

        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    private void withdraw(Account account) {

        double amount = readAmount();

        if (account.withdraw(amount)) {

            transactions.add(new Transaction(
                    "Withdrawal", amount, "Money withdrawn"));

            System.out.println("Withdrawal successful!");
            checkBalance(account);

        } else {
            System.out.println("Invalid amount or insufficient balance.");
        }
    }

    // Transfer money
    private void transfer(Account account) {

        System.out.print("Enter receiver User ID: ");
        String receiverId = sc.nextLine();

        Account receiver = bank.findAccount(receiverId);

        if (receiver == null || receiver == account) {
            System.out.println("Invalid receiver account.");
            return;
        }

        double amount = readAmount();

        if (account.withdraw(amount)) {

            receiver.deposit(amount);

            transactions.add(new Transaction(
                    "Transfer", amount,
                    "Transferred to " + receiverId));

            System.out.println("Transfer successful!");
            checkBalance(account);

        } else {
            System.out.println("Invalid amount or insufficient balance.");
        }
    }

    // Read transaction amount
    private double readAmount() {

        System.out.print("Enter amount: Rs. ");

        try {
            return Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Transaction history
    private void showTransactions() {

        System.out.println("\n====== TRANSACTION HISTORY ======");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
