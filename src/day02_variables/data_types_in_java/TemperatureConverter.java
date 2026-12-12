package day02_variables.data_types_in_java;

/*
Exercise 3: Temperature Converter
Question:
Store the temperature in Celsius and convert it to Fahrenheit.

Formula:
F = (C × 9 / 5) + 32
 */

public class TemperatureConverter {
    public static void main (String[] args) {
    
        double celsius = 30;
        double fahrenheit = (celsius * 9/5) +32;
        
        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + fahrenheit);
    }
}
