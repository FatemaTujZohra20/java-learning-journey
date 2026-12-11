package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 30: Weather advice from temperature sensors
 *
 * CONCEPT: Real-life readings with guards and case null
 *   Some sensors send a Double (like 23.5), older ones send an Integer
 *   (like 23), and a broken sensor sends nothing (null). One switch
 *   handles all of these: "case null" for the missing data, and guards to
 *   turn the temperature into advice.
 *
 * RULES TO REMEMBER:
 *   - Without "case null", a missing reading would crash with
 *     NullPointerException.
 *   - Double and Integer are different types; each needs its own cases.
 *   - We can turn an Integer into a double and reuse one helper method.
 *
 * EXPECTED OUTPUT:
 *   Sensor A (-3.5): Freezing - wear a heavy coat
 *   Sensor B (12): Cool - take a jacket
 *   Sensor C (24.0): Pleasant - enjoy the day
 *   Sensor D (36): Hot - drink plenty of water
 *   Sensor E (null): No data - check the sensor
 *   Sensor F (hot): Invalid reading: hot
 */
public class P30TemperatureAdvisor {

    static String adviceFor(double celsius) {
        if (celsius <= 0) return "Freezing - wear a heavy coat";
        if (celsius < 18) return "Cool - take a jacket";
        if (celsius < 30) return "Pleasant - enjoy the day";
        return "Hot - drink plenty of water";
    }

    static String advise(Object reading) {
        return switch (reading) {
            case null -> "No data - check the sensor"; // broken sensor
            case Double d when d.isNaN() -> "Invalid reading: NaN";
            case Double d -> adviceFor(d);
            case Integer i when i < -90 || i > 60 -> "Out of range: " + i;
            case Integer i -> adviceFor(i); // int is widened to double
            default -> "Invalid reading: " + reading;
        };
    }

    public static void main(String[] args) {
        String[] names = {"A", "B", "C", "D", "E", "F"};
        Object[] readings = {-3.5, 12, 24.0, 36, null, "hot"};

        for (int k = 0; k < names.length; k++) {
            System.out.println("Sensor " + names[k] + " (" + readings[k] + "): " + advise(readings[k]));
        }
    }
}
