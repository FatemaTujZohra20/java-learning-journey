package day03_conditionals.switchlearning.practices;

import java.util.Arrays;

/*
 * PRACTICE 16: Checking array types
 *
 * CONCEPT: Type patterns on arrays
 *   Arrays are objects too, so we can match them with type patterns such
 *   as "case int[] arr" or "case String[] names". After the match, we can
 *   use the array directly, for example read its length or loop over it.
 *
 * RULES TO REMEMBER:
 *   - int[] and Integer[] are different types; one does not match the other.
 *   - String[] is a subtype of Object[], so "case String[]" must come
 *     before "case Object[]".
 *   - Guards work with arrays too, e.g. "when arr.length == 0".
 *
 * EXPECTED OUTPUT:
 *   Empty int array
 *   int array, max = 9
 *   String array: [red, green, blue]
 *   Object array with 2 items
 *   Not an array: hello
 */
public class P16ArrayTypeChecker {

    static String check(Object obj) {
        return switch (obj) {
            case int[] arr when arr.length == 0 -> "Empty int array";
            case int[] arr -> "int array, max = " + Arrays.stream(arr).max().getAsInt();
            case String[] names -> "String array: " + Arrays.toString(names);
            // must be after String[], because String[] is also an Object[]
            case Object[] items -> "Object array with " + items.length + " items";
            default -> "Not an array: " + obj;
        };
    }

    public static void main(String[] args) {
        System.out.println(check(new int[0]));
        System.out.println(check(new int[]{4, 9, 2}));
        System.out.println(check(new String[]{"red", "green", "blue"}));
        System.out.println(check(new Object[]{1, "a"}));
        System.out.println(check("hello"));
    }
}
