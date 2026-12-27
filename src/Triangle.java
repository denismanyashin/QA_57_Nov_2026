public class Triangle extends Shape implements Polygon {
    private final double sideA;
    private final double sideB;
    private final double sideC;

    public Triangle(double a, double b, double c) {
        this(a, b, c, DEFAULT_FILL_COLOR, DEFAULT_BORDER_COLOR);
    }

    public Triangle(double a, double b, double c, Color fillColor, Color borderColor) {
        super(fillColor, borderColor);

        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Triangle sides must be positive!");
        }

        if (a >= b + c || b >= a + c || c >= a + b) {
             throw new IllegalArgumentException("Triangle sides must be shorter than the sum of the remaining sides!");
        }

        sideA = a;
        sideB = b;
        sideC = c;
    }

    @Override
    public double area() {
        double halfPerimeter = perimeter() / 2;
        return Math.sqrt(halfPerimeter * (halfPerimeter - sideA) * (halfPerimeter - sideB) * (halfPerimeter - sideC));
    }

    @Override
    public double[] getSides() {
        return new double[] {sideA, sideB, sideC};
    }
}