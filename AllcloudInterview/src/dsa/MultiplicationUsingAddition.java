package dsa;

public class MultiplicationUsingAddition {
    public static void main(String[] args) {
        int a = 3;
        int b = 4;
        
        int result = multiplyUsingAddition(a, b);
        
        System.out.println("The result of " + a + " * " + b + " is: " + result);
    }
    
    public static int multiplyUsingAddition(int a, int b) {
        int result = 0;
        
        for (int i = 0; i < b; i++) {
            result += a; 
        }
        
        return result;
    }
}