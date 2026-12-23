package day02_variables.advanced_operators.bitwise_operator.xor_operator;

/*
2. Enable/Disable Multiple Features (Feature Flags)
Real-World Use Case:
A web application has these features:
Feature	        Value
---------       ------
Dark Mode	      1
Notifications	  2
Auto Save	      4
Location	      8

Store all enabled features in one integer.
 */

public class FeatureFlags {
    public static void main (String[] args) {
        
        final int DARK_MODE = 1;
        final int NOTIFICATION = 2;
        final int AUTO_SAVE = 4;
        final int LOCATION = 8;
        
        int settings = 0;
        
        // Enable Dark Mode and Auto Save
        settings |= DARK_MODE;
        settings |= AUTO_SAVE;
        
        System.out.println("Current Settings: " + settings);
        
        // Disable Auto Save using XOR (only if enabled)
        if ((settings & AUTO_SAVE) != 0) {
            settings ^= AUTO_SAVE;
        }
        
        System.out.println("Updated Settings: " + settings);
    }
}
