package interface1.exercise4;

public class Exercise4Main {
    public static void main(String[] args) {
        BankClass bank = new BankClass("Demir Bank", "NYC001");

        // Create accounts
        SavingsAccount savings = new SavingsAccount("SAV001", "Alina Joldosheva", 500000, 1.5);
        CurrentAccount current = new CurrentAccount("CUR001", "Bob Clay", 200000, 100000);
        System.out.println("Adding Accounts to Bank");
        bank.addAccount(savings);
        bank.addAccount(current);

        System.out.println("\nInitial Account Status");
        bank.displayAccounts();
        System.out.println("\nTesting Deposits");
        double newBalance = savings.deposit(10000);
        System.out.println("Savings new balance: " + newBalance + "som");

        newBalance = current.deposit(5000);
        System.out.println("Current new balance: " + newBalance + "som");

        System.out.println("\n--- Testing Withdrawals ---");
        newBalance = savings.withdraw(20000);
        System.out.println("Savings after withdrawal: " + newBalance + "som");

        newBalance = current.withdraw(250000);
        System.out.println("Current after withdrawal: " + newBalance + "som");
        System.out.println("\nTesting Interest Calculation");
        double interest = savings.calculateInterest();
        System.out.println("Savings interest earned: " + interest + "som");

        interest = current.calculateInterest();
        System.out.println("Current interest earned: " + interest + "som");

        System.out.println("\nTesting Unique Methods");
        savings.applyInterest();
        current.requestOverdraftIncrease(200000);
        System.out.println("\nFinal Account Status");
        savings.viewBalances();
        System.out.println();
        current.viewBalances();

        System.out.println("\n=== Polymorphic Demonstration ===");
        Account[] accounts = {savings, current};
        for (Account acc : accounts) {
            System.out.println("\nProcessing account:");
            acc.viewBalances();
            acc.deposit(10000);
            acc.withdraw(5000);
        }
    }
}
