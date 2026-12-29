
public class Account {

    private String accountNumber;
    private String userId;
    private String pin;
    private String holderName;
    private double balance;

    // Constructor
    public Account(String accountNumber, String userId,
                   String pin, String holderName, double balance) {

        this.accountNumber = accountNumber;
        this.userId = userId;
        this.pin = pin;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Get account details
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getUserId() {
        return userId;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Verify PIN
    public boolean verifyPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    // Deposit money
    public boolean deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            return true;
        }

        return false;
    }

    // Withdraw money
    public boolean withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }

        return false;
    }
}
