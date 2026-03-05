package interface1.exercise6;

public class Rectangle implements Drawable{
    private int height;
    private int width;

    public Rectangle(int height, int width) {
        this.height = height;
        this.width = width;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a rectangle with height: " + height + " and width: " + width);
    }
}
