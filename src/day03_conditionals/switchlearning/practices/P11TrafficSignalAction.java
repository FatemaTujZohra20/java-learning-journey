package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 11: Traffic signal actions
 *
 * CONCEPT: Enums in pattern switches
 *   When the selector is an enum, a switch that lists every constant is
 *   exhaustive, so no default is needed. Since Java 21 we can also use a
 *   qualified enum constant like "case Signal.RED" when the selector is a
 *   wider type such as Object, and mix it with type patterns.
 *
 * RULES TO REMEMBER:
 *   - On an enum selector we write the short name: case RED.
 *   - On an Object selector we must write the qualified name:
 *     case Signal.RED (the short name RED is not known there).
 *   - Covering all constants of an enum makes the switch exhaustive.
 *
 * EXPECTED OUTPUT:
 *   RED -> Stop
 *   YELLOW -> Slow down
 *   GREEN -> Go
 *   Object RED -> Stop the car
 *   Object GREEN -> Some other signal: GREEN
 *   Object "blink" -> Not a signal: blink
 */
public class P11TrafficSignalAction {

    enum Signal { RED, YELLOW, GREEN }

    static String action(Signal signal) {
        // all three constants are covered, so no default
        return switch (signal) {
            case RED -> "Stop";
            case YELLOW -> "Slow down";
            case GREEN -> "Go";
        };
    }

    static String actionFromObject(Object obj) {
        return switch (obj) {
            case Signal.RED -> "Stop the car";          // qualified constant
            case Signal s -> "Some other signal: " + s; // any other Signal
            case String text -> "Not a signal: " + text;
            default -> "Unknown";
        };
    }

    public static void main(String[] args) {
        for (Signal s : Signal.values()) {
            System.out.println(s + " -> " + action(s));
        }
        System.out.println("Object RED -> " + actionFromObject(Signal.RED));
        System.out.println("Object GREEN -> " + actionFromObject(Signal.GREEN));
        System.out.println("Object \"blink\" -> " + actionFromObject("blink"));
    }
}
