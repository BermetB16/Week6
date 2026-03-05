package obstract.shape3D6;

public class Shape3DMain {
    public static void main(String[] args) {
        Shape3D sphere = new Sphere(7);
        sphere.calculateSurfaceArea();
        sphere.calculateVolume();
        Shape3D cube = new Cube(4);
        cube.calculateVolume();
        cube.calculateSurfaceArea();
    }
}
