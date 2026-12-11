package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 05: Calculating the area of shapes
 *
 * CONCEPT: Sealed interface + records = exhaustive switch
 *   A sealed interface lists all its allowed subtypes with "permits". The
 *   compiler knows the full list, so when we switch over every subtype, it
 *   agrees that nothing is missing and we can leave out default.
 *
 * RULES TO REMEMBER:
 *   - A switch over a sealed type is exhaustive when every permitted
 *     subtype is covered.
 *   - Without default, if we later add a new shape, the compiler shows an
 *     error here, which is exactly what we want.
 *   - Records are implicitly final, so they are allowed in "permits".
 *
 * EXPECTED OUTPUT:
 *   Circle area: 78.54
 *   Square area: 16.00
 *   Rectangle area: 12.00
 */
public class P05ShapeAreaCalculator {

    sealed interface Shape permits Circle, Square, Rectangle {}

    record Circle(double radius) implements Shape {}

    record Square(double side) implements Shape {}

    record Rectangle(double width, double height) implements Shape {}

    static double area(Shape shape) {
        // no default: the compiler knows these are the only three shapes
        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Square s -> s.side() * s.side();
            case Rectangle r -> r.width() * r.height();
        };
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(5), new Square(4), new Rectangle(3, 4)};

        for (Shape shape : shapes) {
            String name = shape.getClass().getSimpleName();
            System.out.printf("%s area: %.2f%n", name, area(shape));
        }
    }
}
