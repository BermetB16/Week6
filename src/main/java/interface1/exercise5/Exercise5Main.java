package interface1.exercise5;

public class Exercise5Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(34.5, 23.75);
        rectangle.getArea();
        rectangle.getPerimeter();

        rectangle.resizeWidth(12.45);
        rectangle.resizeHeight(45.78);
        rectangle.getArea();
        rectangle.getPerimeter();
    }
}
