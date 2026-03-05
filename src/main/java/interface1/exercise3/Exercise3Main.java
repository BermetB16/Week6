package interface1.exercise3;

public class Exercise3Main {
    public static void main(String[] args) {
        Flyable helicopter = new Helicopter("Mi24P", "Top of the MUA");
        helicopter.fly_obj();
        Flyable airplane = new Airplane("Turcish Airline", "285G394", "Gumangi");
        airplane.fly_obj();
        Flyable spacecraft = new Spacecraft("Belka & Strelka", "Mars");
        spacecraft.fly_obj();
    }
}
