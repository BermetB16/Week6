package obstract.bankAccount3;

abstract public class BankAccount {
    protected double balance;

    public BankAccount(double balance) {
         this.balance = balance;
    }

    abstract public void deposit(double amount);
    abstract public void withdraw(double amount);
}
