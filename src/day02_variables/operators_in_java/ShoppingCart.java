package day02_variables.operators_in_java;

/*
1. Shopping Cart Total (Arithmetic Operators)
Operators: +, *
 */

public class ShoppingCart {
    public static void main (String[] args) {
        
        int price = 250;
        int quantity = 100;
        
        int total = price * quantity;
        
        System.out.println("Price per item: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: " + total);
    }
}
