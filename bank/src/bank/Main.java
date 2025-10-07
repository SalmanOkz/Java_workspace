package bank;

public class Main {
    public static void main(String[] args) {
        SavingsAccount savingsAccount = new SavingsAccount("SA123", 1000.0, 0.05);
        savingsAccount.deposit(500.0);
        savingsAccount.withdraw(200.0);

        CheckingAccount checkingAccount = new CheckingAccount("CA456", 2000.0, 1000.0);
        checkingAccount.deposit(300.0);
        checkingAccount.withdraw(2500.0);
    }
}
