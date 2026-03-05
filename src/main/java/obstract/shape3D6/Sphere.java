package obstract.shape3D6;

public class Sphere extends Shape3D{
    private double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public void calculateVolume() {
        System.out.println("The volume of a sphere: " + (4.0/3.0) * Math.PI * Math.pow(radius, 3));
    }

    @Override
    public void calculateSurfaceArea() {
        System.out.println("The surface area of a sphere: " + 4 * Math.PI * Math.pow(radius, 2));
    }
}
