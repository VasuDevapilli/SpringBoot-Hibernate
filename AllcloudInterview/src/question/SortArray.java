package question;

import java.util.Arrays;

//How do you sort an array of integers in ascending order?

public class SortArray {
	
	    public static void main(String[] args) {
	        int[] array = {5, 2, 8, 3, 1, 7};

	        // Sort the array in ascending order
	        Arrays.sort(array);

	        // Print the sorted array
	        System.out.println("Sorted array in ascending order:");
	        System.out.println(Arrays.toString(array));
	    }

}
