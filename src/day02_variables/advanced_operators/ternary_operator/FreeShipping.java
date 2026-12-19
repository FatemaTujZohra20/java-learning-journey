package day02_variables.advanced_operators.ternary_operator;

/*
Example 3: Free Shipping
Use Case:
E-commerce websites offer free shipping above a certain amount.
 */

public class FreeShipping {
    public static void main (String[] args) {
        
        double orderAmount = 1200;
        
        String shipping = (orderAmount >= 1000)
                ? "Free Shipping"
                : "Shipping Charge Applies";
        
        System.out.println(shipping);
    }
}
