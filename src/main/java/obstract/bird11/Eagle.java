package obstract.bird11;

public class Eagle extends Bird{
    @Override
    public void fly() {
        System.out.println("Eagle: Soaring high in the sky with powerful wings");
    }

    @Override
    public void makeSound() {
        System.out.println("Eagle: Screeeech! Screeeech!");
    }
}
