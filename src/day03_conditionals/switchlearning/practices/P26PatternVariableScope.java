package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 26: Where a pattern variable lives
 *
 * CONCEPT: Scope of pattern variables
 *   A pattern variable is created only for its own case. It can be used in
 *   that case's guard and in that case's body, and nowhere else. Because
 *   each case has its own scope, we can reuse the same name in different
 *   cases, even with different types.
 *
 * RULES TO REMEMBER:
 *   - The variable is visible in the guard ("when") and the body of its case.
 *   - It is NOT visible in other cases or after the switch.
 *   - The same name (here "value") can be used again in another case.
 *   - A pattern variable must not have the same name as a local variable
 *     that is already in scope.
 *
 *   This does NOT compile:
 *     String result = switch (obj) {
 *         case String value -> value;
 *         default -> value;      // error: cannot find symbol "value"
 *     };
 *
 * EXPECTED OUTPUT:
 *   String value: book
 *   Integer value: 8
 *   Double value: 0.5
 *   Total length of the label: 9
 */
public class P26PatternVariableScope {

    static String describe(Object obj) {
        return switch (obj) {
            // "value" has a different type in each case, and that is fine
            case String value -> "String value: " + value;
            case Integer value when value > 0 -> "Integer value: " + value;
            case Double value -> "Double value: " + value;
            default -> "Other";
        };
        // "value" does not exist here any more
    }

    public static void main(String[] args) {
        System.out.println(describe("book"));
        System.out.println(describe(8));
        System.out.println(describe(0.5));

        Object label = "Pen ready";
        int length = switch (label) {
            case String text -> text.length(); // text exists only on this line
            default -> 0;
        };
        System.out.println("Total length of the label: " + length);
    }
}
