package obstract.person8;

public class Athlete extends Person8{
    public Athlete(String name) {
        super(name);
    }

    @Override
    public void exercise() {
        System.out.println(name + " athlete runs 5 km every day.");
    }

    @Override
    public void eat() {
        System.out.println(name + " athlete eats high protein meal with vegetables 4 times a day");
    }
}
