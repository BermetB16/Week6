package obstract.employee5;

public class Programmer extends Employee{
    private double baseSalary;
    private double overtimePay;

    public Programmer(String name, double baseSalary, double overtimePay) {
        super(name, "Programmer");
        this.baseSalary = baseSalary;
        this.overtimePay = overtimePay;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + overtimePay;
    }

    @Override
    public void displayInfo() {
        System.out.println("Role: " + role);
        System.out.println("Name: " + name);
        System.out.println("Calculated Salary: $" + calculateSalary());
    }
}
