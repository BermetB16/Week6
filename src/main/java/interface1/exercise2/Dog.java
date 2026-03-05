package interface1.exercise2;

public class Dog implements Animal{
    private String name;

    public Dog(String name) {
        this.name = name;
    }

    @Override
    public void bark() {
        System.out.println("Dog "+name + " is barking");
    }
}
