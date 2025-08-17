package question;

//How do you find the non-matching characters in a string?

import java.util.ArrayList;
import java.util.List;

public class NonMachingChar {
	
	public static void main(String[] args) {
        String str1 = "abcdef";
        String str2 = "abczef";

        List<Character> nonMatchingChars = findNonMatchingCharacters(str1, str2);
        System.out.println("Non-matching characters: " + nonMatchingChars);
    }

    public static List<Character> findNonMatchingCharacters(String str1, String str2) {
        List<Character> nonMatchingChars = new ArrayList<>();

        int length = Math.min(str1.length(), str2.length());
        for (int i = 0; i < length; i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                nonMatchingChars.add(str1.charAt(i));
                nonMatchingChars.add(str2.charAt(i));
            }
        }

        // Handle remaining characters if strings are of different lengths
        if (str1.length() > length) {
            for (int i = length; i < str1.length(); i++) {
                nonMatchingChars.add(str1.charAt(i));
            }
        } else if (str2.length() > length) {
            for (int i = length; i < str2.length(); i++) {
                nonMatchingChars.add(str2.charAt(i));
            }
        }

        return nonMatchingChars;
    }

}
