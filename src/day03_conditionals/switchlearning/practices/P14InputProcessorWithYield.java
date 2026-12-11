package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 14: Processing input with yield
 *
 * CONCEPT: Block bodies with yield
 *   Sometimes one expression is not enough for a case. We can open a block
 *   with { ... } after the arrow, write several statements, and then use
 *   "yield" to give back the value of that case. yield is like return,
 *   but only for the switch, not for the whole method.
 *
 * RULES TO REMEMBER:
 *   - In a switch expression, a block must end with yield (or throw).
 *   - "return" inside a switch expression block is a compile error.
 *   - We can mix short arrow cases and block cases in the same switch.
 *
 * EXPECTED OUTPUT:
 *   "  Hello World  " -> HELLO WORLD (11 chars)
 *   42 -> 42 is even, square is 1764
 *   7 -> 7 is odd, square is 49
 *   [1, 2, 3] -> list with 3 items, sum 6
 *   3.14 -> unsupported input
 */
public class P14InputProcessorWithYield {

    static String process(Object input) {
        return switch (input) {
            case String s -> {
                String cleaned = s.trim().toUpperCase();
                yield cleaned + " (" + cleaned.length() + " chars)";
            }
            case Integer n -> {
                String kind = (n % 2 == 0) ? "even" : "odd";
                // yield gives the value of this case back to the switch
                yield n + " is " + kind + ", square is " + (n * n);
            }
            case int[] numbers -> {
                int sum = 0;
                for (int x : numbers) {
                    sum += x;
                }
                yield "list with " + numbers.length + " items, sum " + sum;
            }
            default -> "unsupported input";
        };
    }

    public static void main(String[] args) {
        System.out.println("\"  Hello World  \" -> " + process("  Hello World  "));
        System.out.println("42 -> " + process(42));
        System.out.println("7 -> " + process(7));
        System.out.println("[1, 2, 3] -> " + process(new int[]{1, 2, 3}));
        System.out.println("3.14 -> " + process(3.14));
    }
}
