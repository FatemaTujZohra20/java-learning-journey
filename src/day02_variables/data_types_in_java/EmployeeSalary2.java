package day02_variables.data_types_in_java;

/*
Exercise 2: Employee Salary
Question:
Create a Java program that stores:

Employee ID
Monthly Salary
Bonus Percentage

Calculate the total salary after adding the bonus.
 */

public class EmployeeSalary2 {
    public static void main (String[] args) {
        
        int employeeId = 101;
        double salary = 50000;
        double bonusPercent = 10;
        
        double bonus = salary * bonusPercent / 100;
        double totalSalary = salary + bonus;
        
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus Percent: " + bonusPercent);
        System.out.println("Total Salary: " + totalSalary);
    }
}
