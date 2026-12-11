package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 08: Rectangle info using var in record patterns
 *
 * CONCEPT: var in record patterns + switch statement form
 *   Inside a record pattern we can write "var" instead of the exact type of
 *   a component. The compiler works out the type for us from the record
 *   header. Here we also use a switch STATEMENT (no value is returned);
 *   each case just prints something.
 *
 * RULES TO REMEMBER:
 *   - "var" is allowed for record components, e.g. Rectangle(var w, var h).
 *   - "var" is NOT allowed as a top-level type pattern: "case var x" does
 *     not compile.
 *   - A pattern switch statement must still be exhaustive.
 *
 * EXPECTED OUTPUT:
 *   Square with side 5
 *   Wide rectangle 8 x 3, area 24
 *   Tall rectangle 2 x 6, area 12
 */
public class P08RectangleInfoWithVar {

    record Rectangle(int width, int height) {}

    static void printInfo(Rectangle rect) {
        // a switch statement: nothing is returned, each case prints a line
        switch (rect) {
            case Rectangle(var w, var h) when w == h ->
                    System.out.println("Square with side " + w);
            case Rectangle(var w, var h) when w > h ->
                    System.out.println("Wide rectangle " + w + " x " + h + ", area " + (w * h));
            // var w and var h are both int, the compiler infers it from the record
            case Rectangle(var w, var h) ->
                    System.out.println("Tall rectangle " + w + " x " + h + ", area " + (w * h));
        }
    }

    public static void main(String[] args) {
        printInfo(new Rectangle(5, 5));
        printInfo(new Rectangle(8, 3));
        printInfo(new Rectangle(2, 6));
    }
}
