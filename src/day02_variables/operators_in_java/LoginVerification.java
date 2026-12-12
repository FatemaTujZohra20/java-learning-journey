package day02_variables.operators_in_java;

/*
3. Login Verification (Comparison Operator)
Operator: ==
 */

public class LoginVerification {
    public static void main (String[] args) {
        
        int enteredPin = 1234;
        int savedPin = 1234;
        
        boolean isCorrect = enteredPin == savedPin;
        
        System.out.println("PIN Verification: " + isCorrect);
    }
}
