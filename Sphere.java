public class Sphere extends Circle {

    public Sphere() {
        super();
    }

    public Sphere(double radius) {
        super(radius);
    }

    public double getVolume() {
        double r = getRadius();
        return (4.0 / 3.0) * Math.PI * r * r * r;
    }
}
