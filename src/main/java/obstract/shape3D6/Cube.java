package obstract.shape3D6;

public class Cube extends Shape3D {
    private double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public void calculateVolume() {
        System.out.println("The volume of a cube: " + Math.pow(side, 3));
    }

    @Override
    public void calculateSurfaceArea() {
        System.out.println("The surface Area of a cube: " + 6 * Math.pow(side, 2));
    }
}
