public interface Polygon extends CanCalculatePerimeter {

    @Override
    default double perimeter() {
        double perimeter = 0;
        for (double side : getSides()) {
            perimeter += side;
        }
        return perimeter;
    }

    double[] getSides();
}
