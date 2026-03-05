package interface1.exercise4;

public class CurrentAccount implements Account{
    private String accountNum;
    private String accountHolderName;
    private double balance;
    private double overdraftLimit;
    public CurrentAccount(String accountNumber, String accountHolderName,
                          double initialBalance, double overdraftLimit) {
        this.accountNum = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.overdraftLimit = overdraftLimit;
    }
    @Override
    public double deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + " to Current Account");
            return balance;
        } else {
            System.out.println("Invalid deposit amount!");
            return balance;
        }
    }

    @Override
    public double withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance + overdraftLimit) {
                balance -= amount;
                System.out.println("Withdrawn $" + amount + " from Current Account");
                if (balance < 0) {
                    System.out.println("Using overdraft. Remaining overdraft: $" + (overdraftLimit + balance));
                }
                return balance;
            } else {
                System.out.println("Withdrawal exceeds overdraft limit of $" + overdraftLimit);
                return balance;
            }
        }else {
        System.out.println("Invalid withdrawal amount!");
        return balance;
        }
    }

    @Override
    public double calculateInterest() {
        System.out.println("Current accounts don't earn interest");
        return 0.0;
    }

    @Override
    public void viewBalances() {
        System.out.println("Savings Account - " + accountHolderName);
        System.out.println("Account Number - " + accountNum);
        System.out.println("Balance: " + balance + "som");
        System.out.println("Overdraft Limit: " + overdraftLimit + "som");
        System.out.println("Available Funds: " + (balance + overdraftLimit) + "som");
    }
    public void requestOverdraftIncrease(double newLimit) {
        if (newLimit > overdraftLimit) {
            System.out.println("Overdraft limit increased from " + " som" +
                    overdraftLimit + " to " + newLimit + " som");
            this.overdraftLimit = newLimit;
        } else {
            System.out.println("New limit must be greater than current limit");
        }
    }
}