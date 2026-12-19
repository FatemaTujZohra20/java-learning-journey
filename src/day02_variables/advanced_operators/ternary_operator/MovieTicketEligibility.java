package day02_variables.advanced_operators.ternary_operator;

/*
Example 1: Movie Ticket Eligibility
Use Case:
An online movie booking system checks whether a customer is
old enough to watch an R-rated movie.
 */

public class MovieTicketEligibility {
    public static void main (String[] args) {
        
        int age = 19;
        
        String result = (age >= 18)
                ? "Ticket Approved"
                : "Ticket Denied";
        
        System.out.println("Customer Age: " + age);
        System.out.println("Customer Result: " + result);
    }
}
