package day02_variables.data_types_in_java;

/*
Exercise 7: Double to Integer
Question:
Store a decimal number in a double variable.
Convert it to an integer using explicit casting.
 */

public class ExplicitCasting {
    public static void main (String[] args) {
        
        double price = 49.99;
        int wholePrice = (int) price;
        
        System.out.println("Original Price: " + price);
        System.out.println("Converted Price: " + wholePrice);
    }
}
