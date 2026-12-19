package day02_variables.advanced_operators.ternary_operator;

/*
Example 2: Employee Bonus
Use Case:
HR decides whether an employee receives a yearly bonus.
 */

public class EmployeeBonus {
    public static void main (String[] args) {
        
        int yearsOfService = 6;
        
        String bonus = (yearsOfService >= 5)
                ? "Bonus Approved"
                : "Bonus Rejected";
        
        System.out.println(bonus);
        
    }
}
