package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 09: Toll booth price calculator
 *
 * CONCEPT: Sealed types + guards for pricing
 *   A toll booth charges different prices for different vehicles. We model
 *   the vehicles as a sealed interface with three records. Guards let us
 *   give special prices inside one type, for example a full bus pays more
 *   than an almost empty bus.
 *
 * RULES TO REMEMBER:
 *   - Each permitted type needs at least one unguarded case (or a case
 *     that always matches) for the switch to be exhaustive.
 *   - Guarded cases for the same type must come before the unguarded one.
 *
 * EXPECTED OUTPUT:
 *   Car with 1 passengers pays $5
 *   Car with 4 passengers pays $3
 *   Bus with 40 passengers pays $25
 *   Bus with 10 passengers pays $15
 *   Truck of 12 tons pays $50
 *   Truck of 3 tons pays $20
 */
public class P09TollBoothCalculator {

    sealed interface Vehicle permits Car, Bus, Truck {}

    record Car(int passengers) implements Vehicle {}

    record Bus(int passengers) implements Vehicle {}

    record Truck(int tons) implements Vehicle {}

    static int toll(Vehicle vehicle) {
        return switch (vehicle) {
            // carpool discount for cars with 3 or more people
            case Car c when c.passengers() >= 3 -> 3;
            case Car c -> 5;
            case Bus b when b.passengers() >= 30 -> 25;
            case Bus b -> 15;
            case Truck t when t.tons() > 10 -> 50;
            case Truck t -> 20;
        };
    }

    static String label(Vehicle vehicle) {
        return switch (vehicle) {
            case Car c -> "Car with " + c.passengers() + " passengers";
            case Bus b -> "Bus with " + b.passengers() + " passengers";
            case Truck t -> "Truck of " + t.tons() + " tons";
        };
    }

    public static void main(String[] args) {
        Vehicle[] queue = {
                new Car(1), new Car(4), new Bus(40),
                new Bus(10), new Truck(12), new Truck(3)
        };

        for (Vehicle v : queue) {
            System.out.println(label(v) + " pays $" + toll(v));
        }
    }
}
