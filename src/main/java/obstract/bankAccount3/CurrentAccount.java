package obstract.bankAccount3;

public class CurrentAccount extends BankAccount{
    public CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    public void deposit(double amount) {
        balance+= amount;
        System.out.println("Current: Deposited " + amount + "$, Balance: " + balance + "$");
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= -1000) {
            balance -= amount;
            System.out.println("Current: Withdrew " + amount +"$, Balance: " + balance + "$");
        } else {
            System.out.println("Current: Cannot withdraw - Overdraft limit $1000 exceeded");
        }
    }
}
