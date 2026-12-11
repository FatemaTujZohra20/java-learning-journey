package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 27: Exhaustiveness errors and how to fix them
 *
 * CONCEPT: A pattern switch must cover every possible value
 *   The compiler checks that a pattern switch can never "fall off the end".
 *   If some value could reach the switch and match no case, the code does
 *   not compile. Below we keep the broken versions as comments and show
 *   the fixed version that actually runs.
 *
 * RULES TO REMEMBER:
 *   - Object selector: we need default or "case Object o".
 *   - Sealed selector: we need a case for every permitted subtype.
 *   - Guarded cases alone never make a switch exhaustive.
 *   - The error message is: "the switch expression does not cover all
 *     possible input values" (or "statement" for a switch statement).
 *
 * EXPECTED OUTPUT:
 *   Object fix: text
 *   Sealed fix: hot coffee
 *   Sealed fix: cold juice
 *   Guard fix: big 50
 *   Guard fix: small 2
 */
public class P27ExhaustivenessErrors {

    sealed interface Drink permits Coffee, Juice {}

    record Coffee() implements Drink {}

    record Juice() implements Drink {}

    /*
     * BROKEN 1: Object selector without default
     *   switch (obj) {
     *       case String s -> "text";
     *       case Integer i -> "number";
     *   }                                // error: does not cover all values
     * FIX: add default.
     */
    static String fixObject(Object obj) {
        return switch (obj) {
            case String s -> "text";
            case Integer i -> "number";
            default -> "other";
        };
    }

    /*
     * BROKEN 2: one permitted subtype is missing
     *   switch (drink) {
     *       case Coffee c -> "hot coffee";
     *   }                                // error: Juice is not covered
     * FIX: add the missing case (no default needed).
     */
    static String fixSealed(Drink drink) {
        return switch (drink) {
            case Coffee c -> "hot coffee";
            case Juice j -> "cold juice";
        };
    }

    /*
     * BROKEN 3: only guarded cases
     *   switch (n) {
     *       case Integer i when i >= 10 -> "big " + i;
     *       case Integer i when i < 10 -> "small " + i;
     *   }                                // error: the compiler does not read guards
     * FIX: make the last case unguarded.
     */
    static String fixGuards(Integer n) {
        return switch (n) {
            case Integer i when i >= 10 -> "big " + i;
            case Integer i -> "small " + i;
        };
    }

    public static void main(String[] args) {
        System.out.println("Object fix: " + fixObject("hi"));
        System.out.println("Sealed fix: " + fixSealed(new Coffee()));
        System.out.println("Sealed fix: " + fixSealed(new Juice()));
        System.out.println("Guard fix: " + fixGuards(50));
        System.out.println("Guard fix: " + fixGuards(2));
    }
}
