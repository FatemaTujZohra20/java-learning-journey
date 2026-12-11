package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 28: Pattern switch as a statement vs as an expression
 *
 * CONCEPT: Statement form vs expression form
 *   A switch EXPRESSION gives back a value (we assign it or return it).
 *   A switch STATEMENT only runs code. For old switches on int, String or
 *   enum, a statement did not need to cover every value. But as soon as a
 *   switch statement uses a pattern or "case null", it must be exhaustive
 *   too, just like an expression.
 *
 * RULES TO REMEMBER:
 *   - Switch expression: always exhaustive.
 *   - Old-style switch statement (constants only, no patterns): may skip
 *     values, nothing happens for them.
 *   - Switch statement with patterns or case null: must be exhaustive.
 *
 * EXPECTED OUTPUT:
 *   Expression: String of 3 chars
 *   Statement: got an Integer 5
 *   Old statement: day 1 is Monday
 *   Old statement: day 9 printed nothing above
 */
public class P28SwitchStatementVsExpression {

    public static void main(String[] args) {
        Object item = "abc";

        // expression form: the switch produces a value
        String text = switch (item) {
            case String s -> "String of " + s.length() + " chars";
            default -> "Not a string";
        };
        System.out.println("Expression: " + text);

        Object other = 5;
        // statement form with patterns: still must be exhaustive, so default is here
        switch (other) {
            case Integer i -> System.out.println("Statement: got an Integer " + i);
            default -> System.out.println("Statement: something else");
        }

        // old-style statement on int: not every value needs a case
        for (int day : new int[]{1, 9}) {
            switch (day) {
                case 1 -> System.out.println("Old statement: day 1 is Monday");
                case 2 -> System.out.println("Old statement: day 2 is Tuesday");
            }
            if (day == 9) {
                System.out.println("Old statement: day 9 printed nothing above");
            }
        }

        /*
         * This does NOT compile: a statement with a pattern but no default
         *   switch (other) {
         *       case Integer i -> System.out.println(i);
         *   }   // error: the switch statement does not cover all possible input values
         */
    }
}
