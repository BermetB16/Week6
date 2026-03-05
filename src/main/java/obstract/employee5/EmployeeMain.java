package obstract.employee5;

public class EmployeeMain {
    public static void main(String[] args) {
        Employee manager = new Manager("Brunov",45000.05,345.06);
        manager.calculateSalary();
        manager.displayInfo();
        Employee programmer = new Programmer("Ivan", 4500000.00, 2357.75);
        programmer.displayInfo();
        programmer.calculateSalary();
    }
}
