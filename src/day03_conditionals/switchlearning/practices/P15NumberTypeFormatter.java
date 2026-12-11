package day03_conditionals.switchlearning.practices;

import java.math.BigDecimal;

/*
 * PRACTICE 15: Formatting different Number types
 *
 * CONCEPT: Switching on Number subtypes
 *   Number is the parent of Integer, Long, Double, BigDecimal and more. We
 *   can switch on a Number and handle each subtype in its own way. But
 *   Number is NOT sealed: anyone can write a new class that extends it. So
 *   the compiler cannot know the full list, and we must add a default (or a
 *   "case Number n") to make the switch exhaustive.
 *
 * RULES TO REMEMBER:
 *   - A switch over a non-sealed type needs default or a total pattern.
 *   - "case Number n" at the end is a total pattern here, it works like
 *     default but also gives us a typed variable.
 *
 * EXPECTED OUTPUT:
 *   Integer: 1,000
 *   Long: 9000000000L
 *   Double: 2.718
 *   BigDecimal: 19.99 (exact)
 *   Other Number (Short): 5
 */
public class P15NumberTypeFormatter {

    static String format(Number number) {
        return switch (number) {
            case Integer i -> String.format("Integer: %,d", i);
            case Long l -> "Long: " + l + "L";
            case Double d -> String.format("Double: %.3f", d);
            case BigDecimal bd -> "BigDecimal: " + bd.toPlainString() + " (exact)";
            // Number is not sealed, so we need a final catch-all case
            case Number n -> "Other Number (" + n.getClass().getSimpleName() + "): " + n;
        };
    }

    public static void main(String[] args) {
        Number[] numbers = {
                1000, 9_000_000_000L, 2.71828,
                new BigDecimal("19.99"), (short) 5
        };

        for (Number n : numbers) {
            System.out.println(format(n));
        }
    }
}
