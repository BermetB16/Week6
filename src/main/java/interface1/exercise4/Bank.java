package interface1.exercise4;

abstract class Bank {
    protected String bankName;
    protected String branchCode;

    public Bank(String bankName, String branchCode) {
        this.bankName = bankName;
        this.branchCode = branchCode;
    }
    public abstract void addAccount(Account account);
    public abstract void displayAccounts();
    public abstract Account findAccount(String accountNumber);
}
