package question;
//How do you find the count for the occurrence of a particular character in a string? 
public class CharCount {
	
	   public static void main(String[] args) {
	        String input = "Hello, World!";
	        char target = 'o';
	        int count = countOccurrences(input, target);
	        System.out.println("The character " + target + ""
	        		+ " appears " + count + " times in the string.");
	    }

	    public static int countOccurrences(String str, char target) {
	        int count = 0;
	        
	        for (int i = 0; i < str.length(); i++) {
	            if (str.charAt(i) == target) {
	                count++;
	            }
	        }
	        
	        return count;
	    }

}
