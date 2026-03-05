package interface1.exercise2;

public class Cat implements Animal{
    private String name;

    public Cat(String name) {
        this.name = name;
    }

    @Override
    public void bark() {
        System.out.println("Cat " + name + " says: Meow Meoww");
    }
}
