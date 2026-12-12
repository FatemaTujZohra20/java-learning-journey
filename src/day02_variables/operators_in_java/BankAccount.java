package day02_variables.operators_in_java;

/*
5. Bank Balance Update (Assignment Operators)
Operators: +=, -=
 */

public class BankAccount {
    public static void main (String[] args) {
        
        double balance =  5000;
        
        balance += 1500;  // Deposit
        balance -= 800;  // Withdrawal
        
        System.out.println("Current Balance: " + balance);
    }
}
