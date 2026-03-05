package obstract.bankAccount3;

public class SavingsAccount extends BankAccount{
    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Savings: Deposited " + amount + "$, Balance: "+ balance + "$");
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= 500) {
            balance -= amount;
            System.out.println("Savings: Withdrew " + amount + "$, Balance: " + balance+ "$");
        } else {
            System.out.println("Savings: Cannot withdraw - Minimum balance 500$ required");
        }
    }
}
