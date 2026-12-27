public abstract class Shape implements Colorable, CanCalculatePerimeter, CanCalculateArea {
    protected static final Color DEFAULT_FILL_COLOR = Color.WHITE;
    protected static final Color DEFAULT_BORDER_COLOR = Color.BLACK;
    protected Color fillColor;
    protected Color borderColor;

    protected Shape() {
        this(DEFAULT_FILL_COLOR, DEFAULT_BORDER_COLOR);
    }

    protected Shape(Color fillColor, Color borderColor) {
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public Color getFillColor() {
        return fillColor;
    }

    @Override
    public void setFillColor(Color color) {
        fillColor = color;
    }

    @Override
    public Color getBorderColor() {
        return borderColor;
    }

    @Override
    public void setBorderColor(Color color) {
        borderColor = color;
    }

    public String features() {
        return getClass().getSimpleName() + ": Perimeter=" + perimeter() + ", area=" + area() + ", fill color=" + fillColor + ", border color=" + borderColor;
    }
}