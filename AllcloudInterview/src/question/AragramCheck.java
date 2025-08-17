package question;

import java.util.HashMap;
import java.util.Map;

//How do you find out if the two given strings are anagrams?

public class AragramCheck {

	public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        boolean isAnagram = areAnagrams(str1, str2);
        System.out.println("Are the strings anagrams? " + isAnagram);
    }

    public static boolean areAnagrams(String str1, String str2) {
        // If lengths are different, they cannot be anagrams
        if (str1.length() != str2.length()) {
            return false;
        }

        // Create a map to count the occurrences of each character
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Count characters in str1
        for (char c : str1.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Count characters in str2 and compare with the map
        for (char c : str2.toCharArray()) {
            if (!charCountMap.containsKey(c)) {
                return false;
            }
            charCountMap.put(c, charCountMap.get(c) - 1);
            if (charCountMap.get(c) == 0) {
                charCountMap.remove(c);
            }
        }

        // If the map is empty, the strings are anagrams
        return charCountMap.isEmpty();
    }
}
