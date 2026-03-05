package interface1.exercise3;

public class Airplane implements Flyable {
    private String airline;
    private String flightNumber;
    private String destination;
    public Airplane(String airline, String flightNumber, String destination) {
        this.airline = airline;
        this.flightNumber = flightNumber;
        this.destination = destination;
    }
    @Override
    public void fly_obj() {
        System.out.println(airline + " Flight " + flightNumber + " is taking off." +
                "\nThe next destination is: " + destination);
    }
}
