package obstract.Shape2;

public class Circle extends Shape{
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public void calculateArea() {
        System.out.println("The area of circle: " + Math.PI * radius * radius);
    }

    @Override
    public void calculatePerimeter() {
        System.out.println("The perimeter or circle: "+2 * Math.PI * radius);
    }
}
