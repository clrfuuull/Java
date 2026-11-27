public class Circle {
    private final double radius;

    public Circle() {
        this(1.0);
    }

    public Circle(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Радиус не может быть отрицательным.");
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
}
