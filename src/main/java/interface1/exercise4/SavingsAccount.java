package interface1.exercise4;

import interface1.exercise4.Account;

public class SavingsAccount implements Account {
    private String accountNum;
    private String accountHolderName;
    private double balance;
    private double interestRate;

    public SavingsAccount(String accountNum, String accountHolderName, double balance, double interestRate) {
        this.accountNum = accountNum;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    @Override
    public double deposit(double amount) {
        if (amount > 0){
            balance+= amount;
            System.out.println("You got deposited for " + amount + "som to Savings Account");
            return balance;
        } else {
            System.out.println("Invalid deposit amount");
            System.out.println("Your current balance: ");
            return balance;
        }
    }

    @Override
    public double withdraw(double amount) {
        if (amount > 0 && amount <= balance){
            balance -= amount;
            System.out.println("Withdrawn " + amount + "som from Savings Account");
            return balance;
        } else if(amount> balance){
            System.out.println("Not enough in balance! Current balance: " + balance + "som");
            return balance;
        } else{
            System.out.println("Invalid withdrawal amount!");
            return balance;
        }
    }

    @Override
    public double calculateInterest() {
        double interest = balance * (interestRate / 100);
        System.out.println("Interest calculated: " + interest + "som at rate " + interestRate + "%");
        return interest;
    }

    @Override
    public void viewBalances() {
        System.out.println("Savings Account - " + accountHolderName);
        System.out.println("Account Number - " + accountNum);
        System.out.println("Balance: " + balance + "som");
        System.out.println("Interest Rate: " + interestRate + "%");
    }
    public void applyInterest() {
        double interest = calculateInterest();
        balance += interest;
        System.out.println("Interest applied. New balance: " + balance + "som");
    }
}
