package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 25: Patterns with the old colon form
 *
 * CONCEPT: "case String s:" with break
 *   Patterns also work with the classic colon style of switch. As always
 *   with the colon form, we need "break" at the end of each case, or the
 *   code continues into the next case (fall-through).
 *
 * RULES TO REMEMBER:
 *   - Falling through INTO a case that declares a pattern variable is a
 *     compile error. The variable would not have a value, because that
 *     pattern never matched.
 *   - So every pattern case in the colon form must end with break, return,
 *     yield or throw before the next pattern case.
 *   - Falling through into default (no pattern variable) is allowed, but
 *     it is easy to get wrong, so we avoid it.
 *
 *   This does NOT compile:
 *     case String s:
 *         System.out.println("String");   // no break here...
 *     case Integer i:                     // error: illegal fall-through
 *         System.out.println(i);          //        to a pattern
 *
 * EXPECTED OUTPUT:
 *   String in upper case: TEA
 *   Integer plus one: 11
 *   Something else: 2.0
 */
public class P25ColonFormPatternSwitch {

    static void handle(Object obj) {
        switch (obj) {
            case String s:
                System.out.println("String in upper case: " + s.toUpperCase());
                break; // required: we cannot fall into "case Integer i"
            case Integer i:
                System.out.println("Integer plus one: " + (i + 1));
                break;
            default:
                System.out.println("Something else: " + obj);
                break;
        }
    }

    public static void main(String[] args) {
        handle("tea");
        handle(10);
        handle(2.0);
    }
}
