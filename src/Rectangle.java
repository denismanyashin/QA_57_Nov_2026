public class Rectangle extends Shape implements Polygon {
    private final double width;
    private final double height;

    public Rectangle(double a, double b) {
        this(a, b, DEFAULT_FILL_COLOR, DEFAULT_BORDER_COLOR);
    }

    public Rectangle(double a, double b, Color fillColor, Color borderColor) {
        super(fillColor, borderColor);

        if (a <= 0 || b <= 0) {
            throw new IllegalArgumentException("Rectangle sides must be positive!");
        }

        width = a;
        height = b;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double[] getSides() {
        return new double[] {width, height, width, height};
    }
}