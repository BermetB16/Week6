package interface1.exercise5;

public class Rectangle implements Resizable{
    private double height;
    private double width;

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
        System.out.println("Current rectangle height: " + height + "and width: " + width);
    }

    @Override
    public void resizeWidth(double width) {
        if(width > 0){
            System.out.println("Resizing width from " + this.width + " to " + width);
            this.width = width;
        } else {
            System.out.println("Width must be positive!");
        }
    }

    @Override
    public void resizeHeight(double height) {
        if(width > 0){
            System.out.println("Resized height from " + this.height + " to " + height);
            this.height = height;
        } else {
            System.out.println("Height must be positive!");
        }
    }
    public void getArea() {
        double area = width * height;
        System.out.println("The area of the rectangle: " + area);
    }

    public void getPerimeter() {
        double perimeter = 2 * (width + height);
        System.out.println("The perimeter of the rectangular: " + perimeter);
    }
}
