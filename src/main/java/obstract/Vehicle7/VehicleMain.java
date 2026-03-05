package obstract.Vehicle7;

public class VehicleMain {
    public static void main(String[] args) {
        Vehicle car = new Car("BMWX7");
        car.startEngine();
        car.stopEngine();

        Vehicle motorcycle = new Motorcycle("Yamaha");
        motorcycle.startEngine();
        motorcycle.stopEngine();
    }
}
