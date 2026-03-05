package obstract.Shape2;

public class ShapeMain {
    public static void main(String[] args) {
        Shape triangle = new Triangle(4.5, 3.4, 4.5);
        triangle.calculateArea();
        triangle.calculatePerimeter();

        Shape circle = new Circle(34.5);
        circle.calculatePerimeter();
        circle.calculateArea();

    }
}
