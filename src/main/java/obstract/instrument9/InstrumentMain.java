package obstract.instrument9;

public class InstrumentMain {
    public static void main(String[] args) {
        Glockenspiel glock = new Glockenspiel();
        Violin violin = new Violin();

        glock.tune();
        glock.play();

        violin.tune();
        violin.play();
    }
}
