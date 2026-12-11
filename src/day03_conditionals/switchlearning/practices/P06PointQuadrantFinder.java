package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 06: Finding the quadrant of a point
 *
 * CONCEPT: Record patterns
 *   A record pattern like "case Point(int x, int y)" checks that the value
 *   is a Point AND takes it apart into its components in one step. We get
 *   x and y directly, without calling p.x() and p.y().
 *
 * RULES TO REMEMBER:
 *   - The components in the pattern follow the order of the record header.
 *   - The names in the pattern (x, y) can be anything we like; only the
 *     types and the order matter.
 *   - Guards can use the extracted components.
 *
 * EXPECTED OUTPUT:
 *   (0, 0) -> origin
 *   (3, 5) -> quadrant I
 *   (-2, 4) -> quadrant II
 *   (-1, -6) -> quadrant III
 *   (7, -3) -> quadrant IV
 *   (0, 9) -> on an axis
 */
public class P06PointQuadrantFinder {

    record Point(int x, int y) {}

    static String quadrant(Point point) {
        return switch (point) {
            case Point(int x, int y) when x == 0 && y == 0 -> "origin";
            case Point(int x, int y) when x > 0 && y > 0 -> "quadrant I";
            case Point(int x, int y) when x < 0 && y > 0 -> "quadrant II";
            case Point(int x, int y) when x < 0 && y < 0 -> "quadrant III";
            case Point(int x, int y) when x > 0 && y < 0 -> "quadrant IV";
            // unguarded record pattern: covers every Point left over
            case Point(int x, int y) -> "on an axis";
        };
    }

    public static void main(String[] args) {
        Point[] points = {
                new Point(0, 0), new Point(3, 5), new Point(-2, 4),
                new Point(-1, -6), new Point(7, -3), new Point(0, 9)
        };

        for (Point p : points) {
            System.out.println("(" + p.x() + ", " + p.y() + ") -> " + quadrant(p));
        }
    }
}
