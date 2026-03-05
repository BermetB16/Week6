package interface1.exercise6;

import java.util.concurrent.locks.ReadWriteLock;

public class Exercise6Main {
    public static void main(String[] args) {
        Circle circle = new Circle(12);
        circle.draw();

        Rectangle rectangle = new Rectangle(23, 12);
        rectangle.draw();

        Triangle triangle = new Triangle(12,23,12);
        triangle.draw();
    }
}
