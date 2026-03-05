package obstract.Vehicle7;

public class Car extends Vehicle{
    private String brand;

    public Car(String brand) {
        this.brand = brand;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car started: AAAAHN AAAHn!");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car stopped");
    }
}
