package obstract.bird11;

public class Hawk extends Bird{
    @Override
    public void fly() {
        System.out.println("Hawk: Gliding swiftly through the air");
    }

    @Override
    public void makeSound() {
        System.out.println("Hawk: Keeeeeer! Keeeeeer!");
    }
}
