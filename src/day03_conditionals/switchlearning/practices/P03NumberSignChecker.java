package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 03: Checking the sign of a number
 *
 * CONCEPT: Guards with "when"
 *   A guard is an extra boolean condition added to a pattern with "when".
 *   The case matches only if the type matches AND the condition is true.
 *   This lets us split one type into several cases (positive, negative,
 *   zero) without nested if statements.
 *
 * RULES TO REMEMBER:
 *   - A guard can only follow a pattern label, not a constant like "case 5".
 *   - A guarded case does not count for exhaustiveness, so we still need an
 *     unguarded case (or default) to cover the rest.
 *   - The pattern variable can be used inside the guard.
 *
 * EXPECTED OUTPUT:
 *   15 is positive
 *   -8 is negative
 *   0 is zero
 */
public class P03NumberSignChecker {

    static String sign(Object obj) {
        return switch (obj) {
            case Integer n when n > 0 -> n + " is positive";
            case Integer n when n < 0 -> n + " is negative";
            // no guard here: this catches the only Integer left, which is 0
            case Integer n -> n + " is zero";
            default -> "Not an integer";
        };
    }

    public static void main(String[] args) {
        System.out.println(sign(15));
        System.out.println(sign(-8));
        System.out.println(sign(0));
    }
}
