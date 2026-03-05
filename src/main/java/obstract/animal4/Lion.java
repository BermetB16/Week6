package obstract.animal4;

public class Lion extends Animal4{
    @Override
    public void eat() {
        System.out.println("Lion hunts zebras, buffalo and etc.");
    }

    @Override
    public void sleep() {
        System.out.println("Lion sleeps 16 hours per day.");
    }
}
