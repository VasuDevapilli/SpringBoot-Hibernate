package question;

//How do you calculate the number of vowels and consonants in a string?


public class NumberVowelsAndConstant {
	 public static void main(String[] args) {
	        String str = "Hello World!";
	        int vowelCount = 0;
	        int consonantCount = 0;
	        
	        // Convert the string to lowercase
	        str = str.toLowerCase();
	        
	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);
	            
	            // Check if the character is a vowel
	            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
	                vowelCount++;
	            }
	            // Check if the character is a consonant (a-z)
	            else if (ch >= 'a' && ch <= 'z') {
	                consonantCount++;
	            }
	        }
	        
	        System.out.println("Number of vowels: " + vowelCount);
	        System.out.println("Number of consonants: " + consonantCount);
	    }
	}



