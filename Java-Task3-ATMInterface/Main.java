
public class Main {

    public static void main(String[] args) {

        // Create Bank object
        Bank bank = new Bank();

        // Create ATM object
        ATM atm = new ATM(bank);

        // Start ATM application
        atm.start();
    }
}
