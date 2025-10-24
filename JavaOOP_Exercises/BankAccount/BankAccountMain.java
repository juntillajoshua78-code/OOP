package BankAccount;

public class BankAccountMain {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("123456", "Alice Smith", 1000);
        acc1.displayAccountInfo();
        acc1.deposit(500);
        acc1.withdraw(200);
        System.out.printf("Balance: $%.2f%n%n", acc1.getBalance());

        SavingsAccount savAcc = new SavingsAccount("789012", "Bob Johnson", 2000, 0.03); // 3% interest rate
        savAcc.displayAccountInfo();
        savAcc.deposit(1000);
        savAcc.applyInterest();
        savAcc.withdraw(500);
        System.out.printf("Balance: $%.2f%n", savAcc.getBalance());
    }
}