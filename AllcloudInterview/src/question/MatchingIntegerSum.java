package question;


//How do you total all of the matching integer elements in an array?

public class MatchingIntegerSum {
	 public static void main(String[] args) {
	        int[] array = {1, 2, 3, 2, 1, 3, 4, 5,2 };
	        int target = 2;
	        int totalSum = 0;

	        for (int i = 0; i < array.length; i++) {
	            if (array[i] == target) {
	                totalSum += array[i];
	            }
	        }

	        System.out.println("Total sum of all matching elements: " + totalSum);
	    }

}
