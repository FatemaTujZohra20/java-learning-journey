package day02_variables.operators_in_java;

/*
2. Student Pass or Fail (Comparison + Logical Operators)

Operators: >=, &&
 */

public class StudentResult {
    public static void main (String[] args) {
        
        int marks = 72;
        int attendance = 85;
        
        boolean passed = marks >= 40 && attendance >= 75;
        
        System.out.println("Marks: " + marks);
        System.out.println("Attendance: " + attendance);
        System.out.println("Passed: " + passed);
    }
}
