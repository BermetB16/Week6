package obstract.shape2D10;

public class Shape2DMain {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(10, 5);
        Circle circle = new Circle(7);

        rect.draw();
        rect.resize(2);

        circle.draw();
        circle.resize(1.5);
    }
}
