package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 21: sealed, final and non-sealed subclasses
 *
 * CONCEPT: How subclass modifiers affect exhaustiveness
 *   Every class in "permits" must say how it can be extended:
 *     final      - no more subclasses
 *     sealed     - only its own permitted subclasses
 *     non-sealed - open again, anyone can extend it
 *   Even a non-sealed subclass is fine for exhaustiveness: when we cover
 *   "case Electronics e", every class that extends Electronics (even ones
 *   we do not know about) is covered too.
 *
 * RULES TO REMEMBER:
 *   - A sealed abstract subtype can be covered by listing all of its own
 *     permitted subclasses (here: FreshFood and FrozenFood cover Food).
 *   - A non-sealed subtype must be covered as a whole ("case Electronics e"),
 *     because unknown subclasses can appear later.
 *   - Covering only Laptop would NOT be enough for Electronics.
 *
 * EXPECTED OUTPUT:
 *   Book "Clean Code" - no tax
 *   Shirt - 5% tax
 *   Bread - 0% tax (fresh food)
 *   Ice cream - 2% tax (frozen food)
 *   Laptop - 15% tax + 2% gadget fee
 *   Headphones - 15% tax
 */
public class P21NonSealedSubclassSwitch {

    sealed interface Product permits Book, Clothing, Food, Electronics {}

    // final: cannot be extended any more
    static final class Book implements Product {
        final String title;
        Book(String title) { this.title = title; }
    }

    // record: implicitly final
    record Clothing(String name) implements Product {}

    // sealed + abstract: the only real Food objects are its two subclasses
    static sealed abstract class Food implements Product permits FreshFood, FrozenFood {
        final String name;
        Food(String name) { this.name = name; }
    }

    static final class FreshFood extends Food {
        FreshFood(String name) { super(name); }
    }

    static final class FrozenFood extends Food {
        FrozenFood(String name) { super(name); }
    }

    // non-sealed: anyone can extend it again
    static non-sealed class Electronics implements Product {
        final String name;
        Electronics(String name) { this.name = name; }
    }

    static class Laptop extends Electronics {
        Laptop() { super("Laptop"); }
    }

    static String tax(Product product) {
        return switch (product) {
            case Book b -> "Book \"" + b.title + "\" - no tax";
            case Clothing c -> c.name() + " - 5% tax";
            // these two together cover the whole sealed Food type
            case FreshFood f -> f.name + " - 0% tax (fresh food)";
            case FrozenFood f -> f.name + " - 2% tax (frozen food)";
            case Laptop l -> l.name + " - 15% tax + 2% gadget fee";
            // required: Electronics is non-sealed, so other subclasses may exist
            case Electronics e -> e.name + " - 15% tax";
        };
    }

    public static void main(String[] args) {
        Product[] cart = {
                new Book("Clean Code"),
                new Clothing("Shirt"),
                new FreshFood("Bread"),
                new FrozenFood("Ice cream"),
                new Laptop(),
                new Electronics("Headphones")
        };

        for (Product p : cart) {
            System.out.println(tax(p));
        }
    }
}
