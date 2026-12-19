package day02_variables.advanced_operators.bitwise_operator;

/*
2. Bitwise OR (|)
=================================
Rule:
-------

1 | 1 = 1
1 | 0 = 1
0 | 1 = 1
0 | 0 = 0

Example:
-----------
12 = 1100
10 = 1010

Result:
----------
1110 = 14

Real-world use:
---------------------------
Enable multiple settings together.

Problem 2 — Enable Features
=====================================
Suppose an app has:

Dark Mode = 1
Notification = 2
Location = 4

User enables Dark Mode and Location.
 */

public class FeatureEnable {
    public static void main (String[] args) {
        int DARK_MODE = 1;
        int NOTIFICATION = 2;
        int LOCATION = 4;
        
        int settings = DARK_MODE | LOCATION;
        
        System.out.println("Settings Value = " + settings);
    }
}
