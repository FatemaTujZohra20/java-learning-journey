package day02_variables.advanced_operators.ternary_operator;

/*
Example 4: Highest Salary
Use Case:
HR compares two salaries.
 */

public class HighestSalary {
    public static void main (String[] args) {
        
        int employeeA = 60000;
        int employeeB = 75000;
        
        int highest = (employeeA > employeeB)
                ? employeeA
                : employeeB;
        
        System.out.println("Highest Salary: " + highest);
    }
}
