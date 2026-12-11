package day03_conditionals.switchlearning.practices;

/*
 * PRACTICE 12: Processing different payments
 *
 * CONCEPT: Real-life sealed types with record patterns and guards
 *   A shop accepts cards, cash and mobile wallets. Each payment type has
 *   different data. We use record patterns to pull out the data we need
 *   and guards to reject payments that are not valid.
 *
 * RULES TO REMEMBER:
 *   - Record patterns give us the components directly, no getters needed.
 *   - Guarded cases for a type come before the unguarded case of that type.
 *   - Because Payment is sealed and every type is covered, no default.
 *
 * EXPECTED OUTPUT:
 *   Card ending 4242 charged $120.00
 *   Card payment of $6000.00 declined: over the limit
 *   Cash received $50.00, change $5.00
 *   Cash $20.00 is not enough for $45.00
 *   Wallet alice@pay charged $30.00
 */
public class P12PaymentProcessor {

    sealed interface Payment permits Card, Cash, Wallet {}

    record Card(String number, double amount) implements Payment {}

    record Cash(double given, double price) implements Payment {}

    record Wallet(String id, double amount) implements Payment {}

    static String process(Payment payment) {
        return switch (payment) {
            case Card(String number, double amount) when amount > 5000 ->
                    String.format("Card payment of $%.2f declined: over the limit", amount);
            case Card(String number, double amount) ->
                    // show only the last 4 digits of the card
                    String.format("Card ending %s charged $%.2f",
                            number.substring(number.length() - 4), amount);
            case Cash(double given, double price) when given < price ->
                    String.format("Cash $%.2f is not enough for $%.2f", given, price);
            case Cash(double given, double price) ->
                    String.format("Cash received $%.2f, change $%.2f", given, given - price);
            case Wallet(String id, double amount) ->
                    String.format("Wallet %s charged $%.2f", id, amount);
        };
    }

    public static void main(String[] args) {
        Payment[] payments = {
                new Card("4111111111114242", 120),
                new Card("4111111111119999", 6000),
                new Cash(50, 45),
                new Cash(20, 45),
                new Wallet("alice@pay", 30)
        };

        for (Payment p : payments) {
            System.out.println(process(p));
        }
    }
}
