package question;
//How do you determine if a string is a palindrome?


public class PalindromeString {
	
	 public static void main(String[] args) {
	        String str = "A man, a plan, a canal, Panama";
	        boolean isPalindrome = isPalindrome(str);
	        System.out.println("Is the string a palindrome? " + isPalindrome);
	    }

	    public static boolean isPalindrome(String str) {
	        if (str == null) {
	            return false;
	        }
	        
	        String cleanedStr = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
	        String reversedStr = new StringBuilder(cleanedStr).reverse().toString();
	        return cleanedStr.equals(reversedStr);
	    }

}
