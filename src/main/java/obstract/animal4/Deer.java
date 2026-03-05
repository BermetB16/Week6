package obstract.animal4;

public class Deer extends Animal4{
    @Override
    public void eat() {
        System.out.println("Deer eats leafs roots and any fruits depending on the weather.");
    }

    @Override
    public void sleep() {
        System.out.println("Deer sleeps 4 hours per day.");
    }
}
