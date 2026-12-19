package day02_variables.advanced_operators.bitwise_operator.xor_operator;

/*
1. Toggle Values (ON ↔ OFF)
Real-World Use Case:
A smart home system allows the user to turn a living room light
ON or OFF with the same button.
 */

public class SmartLightToggle {
    public static void main (String[] args) {
        
        int LIGHT_ON = 1;
        int lightState = LIGHT_ON;
        
        System.out.println("Initial State: " + (lightState == 1 ? "ON" : "OFF"));
        
        // First Button Press
        lightState ^= 1;
        System.out.println("After First Press: " + (lightState == 1 ? "ON" : "OFF"));
        
        // Second Button Press
        lightState ^= 1;
        System.out.println("After Second Press: " + (lightState == 1 ? "ON" : "OFF"));
    }
}
