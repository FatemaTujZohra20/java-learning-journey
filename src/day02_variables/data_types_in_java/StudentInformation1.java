package day02_variables.data_types_in_java;

/*
Exercise 1: Student Information
Question:
Write a Java program to store the following information
using appropriate data types:

Name: Fatema
Age: 30
GPA: 3.95
Grade: A
Passed: true

Print all the information.
 */

public class StudentInformation1 {
    public static void main (String[] args) {
        String name = "Fatema";
        int age = 30;
        double gpa = 3.95;
        char grade = 'A';
        boolean passed = true;
        
        System.out.println("Student Information");
        System.out.println("-----------------------");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("Grade: " + grade);
        System.out.println("Passed: " + passed);
    }
}
