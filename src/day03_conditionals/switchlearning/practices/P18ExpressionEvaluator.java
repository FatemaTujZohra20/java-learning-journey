package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 18: A tiny math expression evaluator
 *
 * CONCEPT: Recursive evaluation with sealed records
 *   An expression like (2 + 3) * 4 is a tree. Each node is either a number
 *   or an operation that holds two smaller expressions. We model the nodes
 *   as records of a sealed interface. Then one switch with record patterns
 *   handles each node, and calls itself again for the smaller parts.
 *
 * RULES TO REMEMBER:
 *   - Record components can have the sealed interface type, which lets us
 *     build trees.
 *   - The switch calls eval() on the parts: this is recursion.
 *   - Expr is sealed and all five records are covered, so no default.
 *
 * EXPECTED OUTPUT:
 *   (2 + 3) * 4 = 20
 *   10 - (6 * 1) = 4
 *   -(7 + 1) = -8
 */
public class P18ExpressionEvaluator {

    sealed interface Expr permits Num, Add, Mul, Neg, Sub {}

    record Num(int value) implements Expr {}

    record Add(Expr left, Expr right) implements Expr {}

    record Sub(Expr left, Expr right) implements Expr {}

    record Mul(Expr left, Expr right) implements Expr {}

    record Neg(Expr inner) implements Expr {}

    static int eval(Expr expr) {
        return switch (expr) {
            case Num(int value) -> value;
            // we evaluate both sides first, then combine them
            case Add(Expr left, Expr right) -> eval(left) + eval(right);
            case Sub(Expr left, Expr right) -> eval(left) - eval(right);
            case Mul(Expr left, Expr right) -> eval(left) * eval(right);
            case Neg(Expr inner) -> -eval(inner);
        };
    }

    public static void main(String[] args) {
        Expr first = new Mul(new Add(new Num(2), new Num(3)), new Num(4));
        Expr second = new Sub(new Num(10), new Mul(new Num(6), new Num(1)));
        Expr third = new Neg(new Add(new Num(7), new Num(1)));

        System.out.println("(2 + 3) * 4 = " + eval(first));
        System.out.println("10 - (6 * 1) = " + eval(second));
        System.out.println("-(7 + 1) = " + eval(third));
    }
}
