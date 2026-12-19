package day02_variables.advanced_operators.bitwise_operator;

/*
1. Bitwise AND (&)

Suppose:
-----------
12 = 1100
10 = 1010
1100
1010
------
1000

Result:
-----------
1000 = 8

Rule:
--------
1 & 1 = 1
1 & 0 = 0
0 & 1 = 0
0 & 0 = 0

Real-world use:
----------------------------
Permission systems
Access control
Network masks
Embedded systems

Problem 1 — Permission Checking
=======================================
Suppose your application stores permissions like this:

Read    = 1
Write   = 2
Execute = 4

A user has:
------------------------
Read + Execute
1 + 4 = 5

1 -> 001
4 -> 100
---------
(OR)-> 101  -> 5

Now check whether the user has Execute permission.
 */

public class PermissionCheck {
    public static void main (String[] args) {
        int READ = 1;
        int WRITE = 2;
        int EXECUTE = 4;
        
        int userPermission = READ | EXECUTE;
        
        // System.out.println("userPermission: " + userPermission);
        
        if ((userPermission & EXECUTE) != 0) {
            System.out.println("Execute Permission Granted");
        } else {
            System.out.println("Permission Denied");
        }
    }
}
