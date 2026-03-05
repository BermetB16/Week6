package interface1.exercise6;

public class Triangle implements Drawable{
    private int sid1, side2, side3;

    public Triangle(int sid1, int side2, int side3) {
        this.sid1 = sid1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a triangle with side1: " + sid1 + ", side2: " + side2 + " and side3: " + side3);
    }
}
