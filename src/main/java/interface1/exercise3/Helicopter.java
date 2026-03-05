package interface1.exercise3;

public class Helicopter implements Flyable{
    private String model;
    private String destination;

    public Helicopter(String model, String destination) {
        this.model = model;
        this.destination = destination;
    }

    @Override
    public void fly_obj() {
        System.out.println(model + " Helicopter is taking off vertically");
        System.out.println("Destination: " + destination);
    }
}
