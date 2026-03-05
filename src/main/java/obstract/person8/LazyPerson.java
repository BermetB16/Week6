package obstract.person8;

public class LazyPerson extends Person8{
    public LazyPerson(String name) {
        super(name);
    }

    @Override
    public void eat() {
        System.out.println("Lazy " + name + " eats gunk food");
    }

    @Override
    public void exercise() {
        System.out.println("Lazy " + name + " goes for a walk from the living room to the kitchen");
    }
}
