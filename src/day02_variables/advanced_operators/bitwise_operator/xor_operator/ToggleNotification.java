package day02_variables.advanced_operators.bitwise_operator.xor_operator;

/*
   XOR with 1 flips the bit.
   XOR with 0 leaves the bit unchanged.
 */

public class ToggleNotification {
    public static void main (String[] args) {
        
        int notification = 1;
        
        notification ^= 1;
        
        // After first press
        System.out.println("After first press: " + notification);
        
        notification ^= 1;
        
        // After second press
        System.out.println("After second press: " + notification);
        
    }
}
