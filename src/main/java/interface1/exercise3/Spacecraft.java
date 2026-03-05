package interface1.exercise3;

public class Spacecraft implements Flyable{
    private String name;
    private String destination;

    public Spacecraft(String name, String destination) {
        this.name = name;
        this.destination = destination;
    }
    @Override
    public void fly_obj() {
        System.out.println("Spacecraft " + name + " is flying to " + destination);
    }
}
