package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 24: Guards with more complex conditions
 *
 * CONCEPT: Guards with &&, || and method calls
 *   A guard is just a boolean expression, so we can combine conditions with
 *   && and ||, and call methods like startsWith() or a helper method of our
 *   own. This keeps the switch flat and easy to read.
 *
 * RULES TO REMEMBER:
 *   - The guard runs only after the type pattern matched, so calling
 *     methods on the pattern variable is safe.
 *   - Using || inside a guard is fine. We can add parentheses to make the
 *     meaning clear.
 *   - Variables used in a guard (from outside) must be final or effectively
 *     final.
 *
 * EXPECTED OUTPUT:
 *   https://example.com -> secure web link
 *   http://example.com -> plain web link
 *   admin@site.org -> email address
 *   racecar -> palindrome word
 *   42 -> even number between 1 and 100
 *   7 -> lucky number
 *   999 -> other number
 *   note -> plain text
 */
public class P24ComplexGuardConditions {

    static boolean isPalindrome(String s) {
        return new StringBuilder(s).reverse().toString().equals(s);
    }

    static String classify(Object obj) {
        return switch (obj) {
            case String s when s.startsWith("https://") -> "secure web link";
            case String s when s.startsWith("http://") -> "plain web link";
            case String s when s.contains("@") && s.contains(".") -> "email address";
            // a helper method can be used in a guard too
            case String s when s.length() > 1 && isPalindrome(s) -> "palindrome word";
            case String s -> "plain text";
            case Integer i when (i == 7 || i == 13) -> "lucky number";
            case Integer i when i % 2 == 0 && i >= 1 && i <= 100 -> "even number between 1 and 100";
            case Integer i -> "other number";
            default -> "unknown";
        };
    }

    public static void main(String[] args) {
        Object[] inputs = {
                "https://example.com", "http://example.com", "admin@site.org",
                "racecar", 42, 7, 999, "note"
        };

        for (Object in : inputs) {
            System.out.println(in + " -> " + classify(in));
        }
    }
}
