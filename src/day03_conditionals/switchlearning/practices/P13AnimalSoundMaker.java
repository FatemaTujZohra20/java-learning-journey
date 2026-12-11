package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 13: Making animal sounds
 *
 * CONCEPT: Sealed abstract class with final subclasses
 *   Sealed types are not only for records. Here Animal is a sealed abstract
 *   class and Dog, Cat and Cow are normal final classes. After a type
 *   pattern matches, we can call methods that exist only in that subclass,
 *   like fetch() on Dog, because the variable already has the Dog type.
 *
 * RULES TO REMEMBER:
 *   - Every permitted subclass must be final, sealed or non-sealed.
 *   - An abstract sealed class cannot be created with new, so the switch
 *     only needs to cover its subclasses to be exhaustive.
 *   - Plain classes (not records) use type patterns, not record patterns.
 *
 * EXPECTED OUTPUT:
 *   Rex says Woof and fetches the ball
 *   Luna says Meow and climbs the tree
 *   Bella says Moo and gives 12 liters of milk
 */
public class P13AnimalSoundMaker {

    static sealed abstract class Animal permits Dog, Cat, Cow {
        final String name;

        Animal(String name) {
            this.name = name;
        }
    }

    static final class Dog extends Animal {
        Dog(String name) { super(name); }

        String fetch() { return "fetches the ball"; }
    }

    static final class Cat extends Animal {
        Cat(String name) { super(name); }

        String climb() { return "climbs the tree"; }
    }

    static final class Cow extends Animal {
        final int milkLiters;

        Cow(String name, int milkLiters) {
            super(name);
            this.milkLiters = milkLiters;
        }
    }

    static String act(Animal animal) {
        return switch (animal) {
            // d is a Dog here, so we can call the Dog-only method fetch()
            case Dog d -> d.name + " says Woof and " + d.fetch();
            case Cat c -> c.name + " says Meow and " + c.climb();
            case Cow c -> c.name + " says Moo and gives " + c.milkLiters + " liters of milk";
        };
    }

    public static void main(String[] args) {
        Animal[] farm = {new Dog("Rex"), new Cat("Luna"), new Cow("Bella", 12)};

        for (Animal a : farm) {
            System.out.println(act(a));
        }
    }
}
