package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 07: Describing a line
 *
 * CONCEPT: Nested record patterns
 *   A record can hold other records. A Line holds two Points. With nested
 *   record patterns we can open the Line and both Points in a single case:
 *   "case Line(Point(int x1, int y1), Point(int x2, int y2))".
 *   This gives us all four numbers at once.
 *
 * RULES TO REMEMBER:
 *   - Record patterns can be nested as deep as we need.
 *   - A nested record pattern does not match if that component is null.
 *     A Line whose start is null does not match Line(Point(...), ...).
 *
 * EXPECTED OUTPUT:
 *   Horizontal line at y = 2
 *   Vertical line at x = 4
 *   Single point at (1, 1)
 *   Sloped line from (0, 0) to (3, 3)
 */
public class P07LineDescriber {

    record Point(int x, int y) {}

    record Line(Point start, Point end) {}

    static String describe(Line line) {
        return switch (line) {
            case Line(Point(int x1, int y1), Point(int x2, int y2))
                    when x1 == x2 && y1 == y2 -> "Single point at (" + x1 + ", " + y1 + ")";
            case Line(Point(int x1, int y1), Point(int x2, int y2))
                    when y1 == y2 -> "Horizontal line at y = " + y1;
            case Line(Point(int x1, int y1), Point(int x2, int y2))
                    when x1 == x2 -> "Vertical line at x = " + x1;
            case Line(Point(int x1, int y1), Point(int x2, int y2)) ->
                    "Sloped line from (" + x1 + ", " + y1 + ") to (" + x2 + ", " + y2 + ")";
            // a Line with a null Point matches none of the nested patterns above
            case Line l -> "Line with a missing point";
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(new Line(new Point(0, 2), new Point(5, 2))));
        System.out.println(describe(new Line(new Point(4, 0), new Point(4, 8))));
        System.out.println(describe(new Line(new Point(1, 1), new Point(1, 1))));
        System.out.println(describe(new Line(new Point(0, 0), new Point(3, 3))));
    }
}
