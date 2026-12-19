package day02_variables.advanced_operators.ternary_operator;

/*
Example 5: Server Status
Use Case:
Display server status on a monitoring dashboard.
 */

public class ServerStatus {
    public static void main (String[] args) {
        
        boolean online = true;
        
        String status = online
                ? "Server Running"
                : "Server Stopped";
        
        System.out.println(status);
    }
}
