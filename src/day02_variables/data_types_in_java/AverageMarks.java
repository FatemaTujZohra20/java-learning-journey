package day02_variables.data_types_in_java;

/*
Exercise 9: Average Marks
Question:
Store marks in three subjects and calculate the average.
 */

public class AverageMarks {
    public static void main (String[] args) {
        
        int math = 35;
        int science = 90;
        int english = 80;
        
        double average = (math + science + english) / 3.0;
        
        System.out.println("Math: " + math);
        System.out.println("Science: " + science);
        System.out.println("English: " + english);
        System.out.println("Average: " + average);
    
    }
}
