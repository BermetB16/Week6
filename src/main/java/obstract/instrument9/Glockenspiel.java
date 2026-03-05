package obstract.instrument9;

public class Glockenspiel extends Instrument {
    @Override
    public void tune() {
        System.out.println("Glockenspiel: Tuning metal bars to correct pitch");
    }

    @Override
    public void play() {
        System.out.println("Glockenspiel: Playing melodic chimes - Ding Ding Ding!");
    }
}
