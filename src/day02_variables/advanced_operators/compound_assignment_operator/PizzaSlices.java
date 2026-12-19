package day02_variables.advanced_operators.compound_assignment_operator;

/*
Example 5: Pizza Sharing
 */

public class PizzaSlices {
    public static void main (String[] args) {
        
        int slices = 17;
        
        slices %= 5;
        
        System.out.println("Remaining Slices: " + slices);
    }
}
