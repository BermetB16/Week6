package obstract.person8;

public class Person8Main {
    public static void main(String[] args) {
        Person8 lazyPerson = new LazyPerson("Bartalamei");
        lazyPerson.eat();
        lazyPerson.exercise();

        Person8 athlete = new Athlete("Bruno");
        athlete.eat();
        athlete.exercise();
    }
}
