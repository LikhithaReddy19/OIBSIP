
import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;

    // Constructor
    public Bank() {
        accounts = new ArrayList<>();

        // First customer account
        accounts.add(new Account(
            "1001",
            "user01",
            "1234",
            "Likhitha",
            10000.0
        ));

        // Second customer account (for transfer testing)
        accounts.add(new Account(
            "1002",
            "user02",
            "5678",
            "Sample Receiver",
            5000.0
        ));
    }

    // Find account using User ID
    public Account findAccount(String userId) {

        for (Account account : accounts) {

            if (account.getUserId().equals(userId)) {
                return account;
            }
        }

        return null;
    }

    // Verify login
    public Account login(String userId, String pin) {

        Account account = findAccount(userId);

        if (account != null && account.verifyPin(pin)) {
            return account;
        }

        return null;
    }
}
