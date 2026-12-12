package day02_variables.data_types_in_java;

/*
Exercise 10: Print Data Type Limits
Question

Write a Java program to print the minimum and maximum values
of the primitive integer types.
 */

public class DataTypeLimits {
    public static void main (String[] args) {
        
        System.out.println("Byte:");
        System.out.println("Min = " + Byte.MIN_VALUE);
        System.out.println("Max = " + Byte.MAX_VALUE);
        
        System.out.println();
        
        System.out.println("Short:");
        System.out.println("Min = " + Short.MIN_VALUE);
        System.out.println("Max = " + Short.MAX_VALUE);
        
        System.out.println();
        
        System.out.println("Integer:");
        System.out.println("Min = " + Integer.MIN_VALUE);
        System.out.println("Max = " + Integer.MAX_VALUE);
        
        System.out.println();
        
        System.out.println("Long:");
        System.out.println("Min = " + Long.MIN_VALUE);
        System.out.println("Max = " + Long.MAX_VALUE);
        
        System.out.println();
    }
}
