package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 02: Handling null in a switch
 *
 * CONCEPT: case null
 *   Before Java 21, a switch threw NullPointerException as soon as the
 *   selector was null. Now we can write "case null" and handle it like any
 *   other value. We can also join it with default: "case null, default".
 *
 * RULES TO REMEMBER:
 *   - default does NOT match null.
 *   - If there is no "case null", a null selector still throws
 *     NullPointerException, even when a default exists.
 *   - "case null, default" is the only way to put null and default together
 *     in one label.
 *
 * EXPECTED OUTPUT:
 *   withCaseNull(null)   -> We got null
 *   withCaseNull("Java") -> Text: Java
 *   withNullDefault(null) -> Null or unknown
 *   withNullDefault(7)    -> Null or unknown
 *   withoutCaseNull(null) -> NullPointerException was thrown
 */
public class P02NullHandlingSwitch {

    static String withCaseNull(Object obj) {
        return switch (obj) {
            case null -> "We got null";
            case String s -> "Text: " + s;
            default -> "Something else";
        };
    }

    static String withNullDefault(Object obj) {
        return switch (obj) {
            case String s -> "Text: " + s;
            // one label covers both null and every other type
            case null, default -> "Null or unknown";
        };
    }

    static String withoutCaseNull(Object obj) {
        return switch (obj) {
            case String s -> "Text: " + s;
            default -> "Something else"; // default does not catch null
        };
    }

    public static void main(String[] args) {
        System.out.println("withCaseNull(null)   -> " + withCaseNull(null));
        System.out.println("withCaseNull(\"Java\") -> " + withCaseNull("Java"));
        System.out.println("withNullDefault(null) -> " + withNullDefault(null));
        System.out.println("withNullDefault(7)    -> " + withNullDefault(7));

        try {
            withoutCaseNull(null);
        } catch (NullPointerException e) {
            System.out.println("withoutCaseNull(null) -> NullPointerException was thrown");
        }
    }
}
