package day02_variables.advanced_operators.bitwise_operator;

/*

This is a general bit manipulation / bit masking problem.

It mainly teaches:

|   → enable/set a bit
&   → check a bit
& ~ → disable/clear a bit

 */

public class PermissionManager {
    public static void main(String[] args) {
        
        final int READ = 1;     // 0001
        final int WRITE = 2;     // 0010
        final int DELETE = 4;     // 0100
        final int EXECUTE = 8;     // 1000
        
        int permissions = 0;
        
        // Enable READ and WRITE
        permissions |= READ;
        permissions |= WRITE;
        
        System.out.println("Current permissions: " + permissions);
        
        // Check WRITE permission
        if((permissions & WRITE) != 0){
            System.out.println("WRITE permission is enabled.");
        }
        
        // Disable WRITE permission
        permissions &= ~WRITE;
        
        System.out.println("After disabling WRITE: " + permissions);
        
        // Check WRITE again
        if((permissions & WRITE) == 0){
            System.out.println("WRITE permission is disabled.");
        }
    }
}
