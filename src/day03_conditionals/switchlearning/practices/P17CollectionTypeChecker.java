package day03_conditionals.switchlearning.practices;

import java.util.List;
import java.util.Map;
import java.util.Set;

/*
 * PRACTICE 17: Checking collection types
 *
 * CONCEPT: Type patterns on generic collections and type erasure
 *   We can match List, Set and Map with type patterns. Because of type
 *   erasure, at runtime Java only knows "this is a List", not "this is a
 *   List<String>". So we use the wildcard form List<?>, which means "a list
 *   of some unknown type". The elements come out as Object.
 *
 * RULES TO REMEMBER:
 *   - "case List<String> list" on an Object selector does NOT compile,
 *     because the element type cannot be checked at runtime.
 *   - "case List<?> list" is the safe form.
 *   - Elements read from List<?> have the type Object.
 *
 * EXPECTED OUTPUT:
 *   List with 3 elements, first = apple
 *   Empty list
 *   Set with 2 elements
 *   Map with 2 entries, keys = [a, b]
 *   Not a collection
 */
public class P17CollectionTypeChecker {

    static String check(Object obj) {
        return switch (obj) {
            case List<?> list when list.isEmpty() -> "Empty list";
            // first element is an Object, the real type is erased at runtime
            case List<?> list -> "List with " + list.size() + " elements, first = " + list.get(0);
            case Set<?> set -> "Set with " + set.size() + " elements";
            case Map<?, ?> map -> "Map with " + map.size() + " entries, keys = " + map.keySet();
            default -> "Not a collection";

            /*
             * Does NOT compile:
             *   case List<String> list -> ...
             * error: Object cannot be safely cast to List<String>
             */
        };
    }

    public static void main(String[] args) {
        System.out.println(check(List.of("apple", "banana", "cherry")));
        System.out.println(check(List.of()));
        System.out.println(check(Set.of(1, 2)));
        System.out.println(check(new java.util.TreeMap<>(Map.of("a", 1, "b", 2))));
        System.out.println(check(42));
    }
}
