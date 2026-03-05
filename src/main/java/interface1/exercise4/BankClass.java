package interface1.exercise4;

import java.util.ArrayList;

public class BankClass extends Bank{
    private ArrayList<Account> accounts;
    public BankClass(String bankName, String branchCode) {
        super(bankName, branchCode);
        accounts = new ArrayList<>();
    }

    @Override
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account has been added successfully.");
    }

    @Override
    public void displayAccounts() {
        System.out.println("All accounts in " + bankName + ".");
        for (Account c : accounts){
            c.viewBalances();
            System.out.println("------------");
        }
    }

    @Override
    public Account findAccount(String accountNumber) {
        if (!accounts.isEmpty()){
            return accounts.get(0);
        }
        return null;
    }
}
