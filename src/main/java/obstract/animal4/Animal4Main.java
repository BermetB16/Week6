package obstract.animal4;

public class Animal4Main {
    public static void main(String[] args) {
        Animal4 tiger = new Tiger();
        tiger.sleep();
        tiger.eat();

        Animal4 lion = new Lion();
        lion.sleep();
        lion.eat();

        Animal4 deer = new Deer();
        deer.eat();
        deer.sleep();
    }
}