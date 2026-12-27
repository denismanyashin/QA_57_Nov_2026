public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Rectangle(4, 5);
        shapes[1] = new Triangle(5, 6, 9, Color.GREEN, Color.RED);
        shapes[2] = new Circle(3, Color.YELLOW, Color.BLACK);

        for (Shape s : shapes) {
            System.out.println(s.features());
        }
    }
}