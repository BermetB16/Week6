package obstract.geometricShape12;

public class GeometricShapeMain {
    public static void main(String[] args) {
        Triangle triangle = new Triangle(3, 3, 5);
        Square square = new Square(6);

        System.out.println("Area of a triangle: " + triangle.area());
        System.out.println("Perimeter of a triangle: " + triangle.perimeter());

        System.out.println("Area of a square: " + square.area());
        System.out.println("Perimeter of a square: " + square.perimeter());
    }
}
