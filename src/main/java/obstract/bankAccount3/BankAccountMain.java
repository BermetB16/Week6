package obstract.bankAccount3;

public class BankAccountMain {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(1000.00);
        CurrentAccount current = new CurrentAccount(500.00);

        savings.deposit(200);
        savings.withdraw(300);
        savings.withdraw(500);

        current.deposit(300);
        current.withdraw(1000);
        current.withdraw(600);
    }
}
