package Bank;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts;

    // Constructor
    public Bank() {
        accounts = new ArrayList<>();
    }

    // Add account
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added: " + account.getAccountNumber());
    }

    // Remove account by account number
    public void removeAccount(String accountNumber) {
        Account toRemove = findAccount(accountNumber);
        if (toRemove != null) {
            accounts.remove(toRemove);
            System.out.println("Account removed: " + accountNumber);
        } else {
            System.out.println("Account not found: " + accountNumber);
        }
    }

    // Deposit to an account
    public void depositToAccount(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    // Withdraw from an account
    public void withdrawFromAccount(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    // Display all accounts
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts in the bank.");
        } else {
            for (Account account : accounts) {
                account.displayAccountInfo();
            }
        }
    }

    // Helper: Find account by account number
    private Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }
}
