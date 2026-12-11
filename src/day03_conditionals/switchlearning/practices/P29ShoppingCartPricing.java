package day03_conditionals.switchlearning.practices;

import java.util.List;

/*
 * PRACTICE 29: Pricing a shopping cart
 *
 * CONCEPT: Real-life sealed items, record patterns and discount guards
 *   A cart can hold three kinds of items: products sold by piece, products
 *   sold by weight, and gift cards. We use record patterns to read each
 *   item, guards to apply discounts, and a loop to add up the total.
 *
 * RULES TO REMEMBER:
 *   - Each guarded discount case must come before the normal case of the
 *     same type.
 *   - Because CartItem is sealed and fully covered, adding a new item type
 *     later will force us to update this switch.
 *
 * EXPECTED OUTPUT:
 *   Pen x2 = 3.00
 *   Notebook x10 = 36.00 (10% bulk discount)
 *   Apples 1.5 kg = 6.00
 *   Cheese 2.5 kg = 30.00 (2 kg+ deal: 20% off)
 *   Gift card = 25.00 (no discount)
 *   TOTAL = 100.00
 */
public class P29ShoppingCartPricing {

    sealed interface CartItem permits PieceItem, WeightItem, GiftCard {}

    record PieceItem(String name, double unitPrice, int quantity) implements CartItem {}

    record WeightItem(String name, double pricePerKg, double kg) implements CartItem {}

    record GiftCard(double value) implements CartItem {}

    static double price(CartItem item) {
        return switch (item) {
            // buying 10 or more pieces gives 10% off
            case PieceItem(String name, double unit, int qty) when qty >= 10 -> unit * qty * 0.9;
            case PieceItem(String name, double unit, int qty) -> unit * qty;
            case WeightItem(String name, double perKg, double kg) when kg >= 2 -> perKg * kg * 0.8;
            case WeightItem(String name, double perKg, double kg) -> perKg * kg;
            case GiftCard(double value) -> value;
        };
    }

    static String line(CartItem item) {
        String price = String.format("%.2f", price(item));
        return switch (item) {
            case PieceItem(String name, double unit, int qty) when qty >= 10 ->
                    name + " x" + qty + " = " + price + " (10% bulk discount)";
            case PieceItem(String name, double unit, int qty) -> name + " x" + qty + " = " + price;
            case WeightItem(String name, double perKg, double kg) when kg >= 2 ->
                    name + " " + kg + " kg = " + price + " (2 kg+ deal: 20% off)";
            case WeightItem(String name, double perKg, double kg) -> name + " " + kg + " kg = " + price;
            case GiftCard g -> "Gift card = " + price + " (no discount)";
        };
    }

    public static void main(String[] args) {
        List<CartItem> cart = List.of(
                new PieceItem("Pen", 1.50, 2),
                new PieceItem("Notebook", 4.00, 10),
                new WeightItem("Apples", 4.00, 1.5),
                new WeightItem("Cheese", 15.00, 2.5),
                new GiftCard(25.00)
        );

        double total = 0;
        for (CartItem item : cart) {
            System.out.println(line(item));
            total += price(item);
        }
        System.out.printf("TOTAL = %.2f%n", total);
    }
}
