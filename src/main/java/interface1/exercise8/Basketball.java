package interface1.exercise8;

public class Basketball implements  Playable{

    @Override
    public void play() {
        System.out.println("Playing Basketball: 🏀");
        System.out.println("5 players per team, shoot through the hoop!");
    }
}
