public class Multi_Shapes_Calculator {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        System.out.println("Circle Area: " + circle.getArea());

        Cylinder cylinder = new Cylinder(5, 10);
        System.out.println("Cylinder Volume: " + cylinder.getVolume());

        Sphere sphere = new Sphere(5);
        System.out.println("Sphere Volume: " + sphere.getVolume());
    }
}
