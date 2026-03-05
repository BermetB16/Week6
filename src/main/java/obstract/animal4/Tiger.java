package obstract.animal4;

public class Tiger extends Animal4{
    @Override
    public void eat() {
        System.out.println("Tigers eat big mammals and smaller if needed");
    }

    @Override
    public void sleep() {
        System.out.println("Tigers sleeps 17 hours per day.");
    }
}
