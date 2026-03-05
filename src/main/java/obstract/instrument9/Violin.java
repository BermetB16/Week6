package obstract.instrument9;

public class Violin extends Instrument{
    @Override
    public void tune() {
        System.out.println("Violin: Tightening the strings - E, A, D, G");
    }

    @Override
    public void play() {
        System.out.println("Violin: Playing smooth notes - Zing Zing Zing!");
    }
}
