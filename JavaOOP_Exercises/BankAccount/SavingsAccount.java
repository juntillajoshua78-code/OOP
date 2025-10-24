package BankAccount;

public class SavingsAccount extends BankAccount {
    private double interestRate; // as a decimal (e.g., 0.05 for 5%)

    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance, double interestRate) {
        super(accountNumber, accountHolderName, initialBalance);
        this.interestRate = interestRate;
    }

    // Apply interest to the balance
    public void applyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.printf("Interest applied: $%.2f. New balance: $%.2f%n", interest, balance);
    }

    // Optionally, override display method to show interest rate
    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.printf("Interest Rate: %.2f%%%n", interestRate * 100);
    }
}
