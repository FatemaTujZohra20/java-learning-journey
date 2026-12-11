package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 01: Finding the type of an Object
 *
 * CONCEPT: Type patterns in switch
 *   A type pattern like "case String s" does two jobs at once: it checks
 *   the type of the value, and if the check passes, it gives us a new
 *   variable "s" that is already cast to String. We no longer need a
 *   separate instanceof check and a manual cast.
 *
 * RULES TO REMEMBER:
 *   - When the selector is Object, the switch must be exhaustive, so we need
 *     a default (or a "case Object o") at the end.
 *   - The pattern variable (s, i, d) only exists inside its own case.
 *   - Cases are checked from top to bottom; the first match wins.
 *
 * EXPECTED OUTPUT:
 *   String of length 5: hello
 *   Integer, doubled: 84
 *   Double, rounded: 4
 *   Boolean: true
 *   Some other type: Character
 */
public class P01TypeOfObjectFinder {

    static String describe(Object obj) {
        return switch (obj) {
            case String s -> "String of length " + s.length() + ": " + s;
            case Integer i -> "Integer, doubled: " + (i * 2);
            case Double d -> "Double, rounded: " + Math.round(d);
            case Boolean b -> "Boolean: " + b;
            // Object can be anything, so without default this would not compile
            default -> "Some other type: " + obj.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        Object[] values = {"hello", 42, 3.7, true, 'x'};

        for (Object value : values) {
            System.out.println(describe(value));
        }
    }
}
