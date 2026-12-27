public class Circle extends Shape {
    private final double radius;

    public Circle(double r) {
        this(r, DEFAULT_FILL_COLOR, DEFAULT_BORDER_COLOR);
    }

    public Circle(double r, Color fillColor, Color borderColor) {
        super(fillColor, borderColor);

        if (r <= 0) {
            throw new IllegalArgumentException("Circle radius must be positive!");
        }

        radius = r;
    }

    @Override
    public double perimeter() {
        return radius * 2 * Math.PI;
    }

    @Override
    public double area() {
        return radius * radius * Math.PI;
    }

    @Override
    public String features() {
        return getClass().getSimpleName() + ": Circumference=" + perimeter() + ", area=" + area() + ", fill color=" + fillColor + ", border color=" + borderColor;
    }
}