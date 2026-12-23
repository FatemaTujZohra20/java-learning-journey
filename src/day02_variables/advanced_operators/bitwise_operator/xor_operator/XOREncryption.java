package day02_variables.advanced_operators.bitwise_operator.xor_operator;

/*
    Encryption and Decryption
=================================
Real-World Use Case:
------------------------
A messaging application wants to hide sensitive data before storing it.

XOR has a useful property:
--------------------------------
    Original ^ Key = Encrypted
    Encrypted ^ Key = Original

 */

public class XOREncryption {
    public static void main (String[] args) {
        
        String message = "JAVA";
        char key = 'K';
        
        StringBuilder encrypted = new StringBuilder();
        
        for(char ch : message.toCharArray()) {
            encrypted.append((char) (ch ^ key));
        }
        
        System.out.println("Encrypted: " + encrypted);
        
        StringBuilder decrypted = new StringBuilder();
        
        for(char ch : encrypted.toString().toCharArray()) {
            decrypted.append((char) (ch ^ key));
        }
        
        System.out.println("Decrypted: " + decrypted);
        
    }
}
