package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 22: Generic records in patterns
 *
 * CONCEPT: Record patterns with a generic record Box<T>
 *   A generic record like Box<T> can hold any type. When the selector is
 *   Box<String>, the compiler already knows what is inside, so we can write
 *   "case Box<String>(var s)" or let Java infer it with "case Box(var s)".
 *   When the selector is Box<?> (unknown content), we check the content's
 *   type with a nested type pattern: "case Box<?>(String s)".
 *
 * RULES TO REMEMBER:
 *   - Generic type arguments can be inferred in record patterns: Box(var s).
 *   - On Box<?> the content is Object, so we use type patterns inside.
 *   - A nested type pattern like "String s" does not match a null content,
 *     so a Box holding null falls through to the last case.
 *
 * EXPECTED OUTPUT:
 *   Box of String: GIFT (4 letters)
 *   Unknown box holds String: book
 *   Unknown box holds Integer: 99
 *   Unknown box holds something else: 1.5
 *   Unknown box is empty
 */
public class P22GenericRecordPattern {

    record Box<T>(T content) {}

    static String openStringBox(Box<String> box) {
        return switch (box) {
            // the type argument is known, so s is a String
            case Box<String>(var s) -> "Box of String: " + s.toUpperCase() + " (" + s.length() + " letters)";
        };
    }

    static String openAnyBox(Box<?> box) {
        return switch (box) {
            case Box<?>(String s) -> "Unknown box holds String: " + s;
            case Box<?>(Integer i) -> "Unknown box holds Integer: " + i;
            // inferred form: Box(var other) means Box<?>(var other)
            case Box(var other) when other != null -> "Unknown box holds something else: " + other;
            case Box<?> b -> "Unknown box is empty";
        };
    }

    public static void main(String[] args) {
        System.out.println(openStringBox(new Box<>("gift")));
        System.out.println(openAnyBox(new Box<>("book")));
        System.out.println(openAnyBox(new Box<>(99)));
        System.out.println(openAnyBox(new Box<>(1.5)));
        System.out.println(openAnyBox(new Box<>(null)));
    }
}
