package Bank;

public class BankMain {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Create and add accounts
        Account acc1 = new Account("1001", "Alice", 5000);
        Account acc2 = new Account("1002", "Bob", 3000);

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        // Perform operations
        bank.depositToAccount("1001", 1500);
        bank.withdrawFromAccount("1002", 1000);

        // Try to withdraw more than balance
        bank.withdrawFromAccount("1002", 5000);

        // Remove account
        bank.removeAccount("1001");

        // Display all accounts
        System.out.println("\nCurrent Accounts in Bank:");
        bank.displayAllAccounts();
    }
}
