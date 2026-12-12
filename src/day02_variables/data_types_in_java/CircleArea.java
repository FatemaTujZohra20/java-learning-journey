package day02_variables.data_types_in_java;

/*
Exercise 4: Circle Area
Question
Store the radius of a circle and calculate its area.

Formula:
Area = π × r × r
 */

public class CircleArea {
    public static void main (String[] args) {
        
        double radius = 7.5;
        double pi = 3.14159;
        
        double area = pi * radius * radius;
        
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + area);
    }
}
