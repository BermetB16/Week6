package obstract.Vehicle7;

public class Motorcycle extends Vehicle{
    private String brand;

    public Motorcycle(String brand) {
        this.brand = brand;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle started: Brrrrn brn brrrrrn");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle stopped.");
    }
}
