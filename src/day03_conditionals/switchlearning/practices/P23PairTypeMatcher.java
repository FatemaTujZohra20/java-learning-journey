package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 23: Matching the types inside a pair
 *
 * CONCEPT: Type patterns inside record components
 *   A Pair holds two Objects. Inside the record pattern we do not have to
 *   write Object for each part; we can write a more specific type, like
 *   "case Pair(String a, Integer b)". The case matches only when the first
 *   part is a String AND the second part is an Integer.
 *
 * RULES TO REMEMBER:
 *   - Each component in a record pattern can be its own type pattern.
 *   - A component pattern like "String a" does not match a null component.
 *   - "case Pair(Object a, Object b)" at the end matches any Pair, even one
 *     with nulls, because Object is total for an Object component.
 *
 * EXPECTED OUTPUT:
 *   Name and age: Ali is 30
 *   Two numbers, sum = 12
 *   Two texts: Hello World
 *   Mixed pair: [true, 2.5]
 *   Mixed pair: [null, x]
 */
public class P23PairTypeMatcher {

    record Pair(Object first, Object second) {}

    static String match(Pair pair) {
        return switch (pair) {
            case Pair(String name, Integer age) -> "Name and age: " + name + " is " + age;
            case Pair(Integer a, Integer b) -> "Two numbers, sum = " + (a + b);
            case Pair(String a, String b) -> "Two texts: " + a + " " + b;
            // Object matches every component, including null
            case Pair(Object a, Object b) -> "Mixed pair: [" + a + ", " + b + "]";
        };
    }

    public static void main(String[] args) {
        System.out.println(match(new Pair("Ali", 30)));
        System.out.println(match(new Pair(5, 7)));
        System.out.println(match(new Pair("Hello", "World")));
        System.out.println(match(new Pair(true, 2.5)));
        System.out.println(match(new Pair(null, "x")));
    }
}
