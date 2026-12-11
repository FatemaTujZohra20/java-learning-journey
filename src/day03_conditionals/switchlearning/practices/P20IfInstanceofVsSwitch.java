package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 20: instanceof chain vs pattern switch
 *
 * CONCEPT: Same logic written two ways
 *   Before pattern switches, we wrote a long if / else if chain with
 *   instanceof. Java 16 added pattern matching for instanceof, which saves
 *   the cast. A pattern switch goes one step further: it is shorter, it
 *   can return a value directly, and the compiler checks the case order.
 *
 * RULES TO REMEMBER:
 *   - "obj instanceof String s" also declares a pattern variable s.
 *   - An if chain is never checked for exhaustiveness; a switch expression is.
 *   - Both versions must give the same answers.
 *
 * EXPECTED OUTPUT:
 *   if-chain: Text with 4 letters | switch: Text with 4 letters
 *   if-chain: Big number 500 | switch: Big number 500
 *   if-chain: Small number 3 | switch: Small number 3
 *   if-chain: Nothing | switch: Nothing
 *   if-chain: Unknown | switch: Unknown
 */
public class P20IfInstanceofVsSwitch {

    // old style: instanceof with pattern variables, one branch after another
    static String withIfChain(Object obj) {
        if (obj == null) {
            return "Nothing";
        } else if (obj instanceof String s) {
            return "Text with " + s.length() + " letters";
        } else if (obj instanceof Integer i && i > 100) {
            return "Big number " + i;
        } else if (obj instanceof Integer i) {
            return "Small number " + i;
        } else {
            return "Unknown";
        }
    }

    // new style: the same logic as one switch expression
    static String withSwitch(Object obj) {
        return switch (obj) {
            case null -> "Nothing";
            case String s -> "Text with " + s.length() + " letters";
            case Integer i when i > 100 -> "Big number " + i;
            case Integer i -> "Small number " + i;
            default -> "Unknown";
        };
    }

    public static void main(String[] args) {
        Object[] inputs = {"Java", 500, 3, null, 1.5};

        for (Object in : inputs) {
            System.out.println("if-chain: " + withIfChain(in) + " | switch: " + withSwitch(in));
        }
    }
}
