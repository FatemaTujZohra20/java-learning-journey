package day02_variables.advanced_operators.compound_assignment_operator;

/*
Example 4: Installment Payment
 */

public class EMI {
    public static void main (String[] args) {
        
        int amount = 36000;
        
        amount /= 12;
        
        System.out.println("Monthly Payment = " + amount);
    }
}
