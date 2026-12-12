package day02_variables.data_types_in_java;

/*
Exercise 5: Character and ASCII Value
Question:
Create a character variable containing 'J'
and print both the character and its ASCII (Unicode) value.
 */

public class CharacterExample {
    public static void main (String[] args) {
        
        char letter = 'J';
        
        System.out.println("Character: " + letter);
        
        System.out.println("ASCII value: " + (int) letter);
    }
}
