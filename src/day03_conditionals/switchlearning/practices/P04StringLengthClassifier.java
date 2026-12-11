package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 04: Classifying words by length
 *
 * CONCEPT: Guards on a String selector
 *   The selector does not have to be Object. Here it is a String, and we use
 *   "case String s when ..." to sort words into groups. The final
 *   "case String s" has no guard, so it matches every remaining String.
 *
 * RULES TO REMEMBER:
 *   - An unguarded "case String s" on a String selector covers every value,
 *     so the switch is exhaustive and no default is needed.
 *   - Adding a default after it would be a compile error, because
 *     "case String s" already dominates everything.
 *
 * EXPECTED OUTPUT:
 *   "" -> empty
 *   "hi" -> short
 *   "switch" -> medium
 *   "polymorphism" -> long
 */
public class P04StringLengthClassifier {

    static String classify(String word) {
        return switch (word) {
            case String s when s.isEmpty() -> "empty";
            case String s when s.length() <= 3 -> "short";
            case String s when s.length() <= 8 -> "medium";
            case String s -> "long"; // total pattern, so no default needed
        };
    }

    public static void main(String[] args) {
        String[] words = {"", "hi", "switch", "polymorphism"};

        for (String w : words) {
            System.out.println("\"" + w + "\" -> " + classify(w));
        }
    }
}
