package day02_variables.data_types_in_java;

/*
Exercise 6: Integer to Double
Question:
Store an integer value and assign it
to a double variable. Print both values.
 */

public class TypeCastingExample {
    public static void main (String[] args) {
        
        int number = 25;
        
        // Implicit casting (widening)
        // This is implicit casting (also called widening conversion).
        // Java automatically converts the int value 25 to the double
        // value 25.0. No cast is required.
        double decimalNumber = number;
        
        // Explicit casting (still widening, but unnecessary)
        // Explicit casting is only required when converting
        // from a larger type to a smaller type (from double to int).
        double anotherDecimal = (double) number;
        
        System.out.println("Integer: " + number);
        System.out.println("Implicit Casting: " + decimalNumber);
        System.out.println("Explicit Casting: " + anotherDecimal);
    }
}
