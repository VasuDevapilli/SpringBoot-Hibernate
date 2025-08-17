package question;

//How do you calculate the number of numerical digits in a string?


public class CountDigits {
	 public static void main(String[] args) {
	        String input = "Hello123World456!";
	        int numberOfDigits = countDigits(input);
	        System.out.println("Number of digits in the string: " + numberOfDigits);
	    }

	    public static int countDigits(String str) {
	        int count = 0;
	        
	        for (int i = 0; i < str.length(); i++) {
	            if (Character.isDigit(str.charAt(i))) {
	                count++;
	            }
	        }
	        
	        return count;
	    }

}
