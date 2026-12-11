package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 10: The order of cases (dominance)
 *
 * CONCEPT: Dominance - specific cases before general ones
 *   A case "dominates" another when it matches everything the other one
 *   would match. If a general case comes first, the specific case below it
 *   can never run, and the compiler refuses to compile it. So we always
 *   put the most specific cases at the top.
 *
 * RULES TO REMEMBER:
 *   - "case CharSequence cs" dominates "case String s" (String is a
 *     CharSequence), so String must come first.
 *   - An unguarded "case Integer i" dominates "case Integer i when i > 0".
 *   - A guarded case never dominates anything, because its guard may fail.
 *   - default must come after all pattern cases.
 *
 * EXPECTED OUTPUT:
 *   String: abc
 *   Other CharSequence: xyz
 *   Positive Integer: 10
 *   Other Integer: -4
 *   Something else
 */
public class P10CaseOrderRules {

    static String check(Object obj) {
        return switch (obj) {
            case String s -> "String: " + s;              // specific first
            case CharSequence cs -> "Other CharSequence: " + cs; // then general
            case Integer i when i > 0 -> "Positive Integer: " + i;
            case Integer i -> "Other Integer: " + i;
            default -> "Something else";
        };
    }

    /*
     * The versions below do NOT compile. We keep them as comments to
     * remember the error.
     *
     * 1) General type before a specific type:
     *
     *    switch (obj) {
     *        case CharSequence cs -> ...
     *        case String s -> ...        // error: this case label is dominated
     *        default -> ...              //        by a preceding case label
     *    }
     *
     * 2) Unguarded case before a guarded case of the same type:
     *
     *    switch (obj) {
     *        case Integer i -> ...
     *        case Integer i when i > 0 -> ...   // error: dominated
     *        default -> ...
     *    }
     */

    public static void main(String[] args) {
        System.out.println(check("abc"));
        System.out.println(check(new StringBuilder("xyz")));
        System.out.println(check(10));
        System.out.println(check(-4));
        System.out.println(check(2.5));
    }
}
