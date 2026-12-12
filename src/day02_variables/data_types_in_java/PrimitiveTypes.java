package day02_variables.data_types_in_java;

/*
Exercise 8: Primitive Data Types
Question:
Declare one variable for each primitive data type
in Java and print them.
 */

public class PrimitiveTypes {
    public static void main (String[] args) {
        
        byte b = 100;
        short s = 20000;
        int i = 100000;
        long l = 9000000000L;
        float f = 25.5f;
        double d = 123.456;
        char c = 'A';
        boolean bool = true;
        
        System.out.println("Byte: " + b);
        System.out.println("Short: " + s);
        System.out.println("Int: " + i);
        System.out.println("Long: " + l);
        System.out.println("Float: " + f);
        System.out.println("Double: " + d);
        System.out.println("Char: " + c);
        System.out.println("Boolean: " + bool);
    }
}
