package question;


//How do you find the maximum element in an array?
public class FindMaxInArray {
	 public static void main(String[] args) {
	        int[] array = {3, 5, 7, 2, 8, -1, 4, 10, 12};

	        // Call the method to find the maximum element
	        int maxElement = findMax(array);

	        // Print the maximum element
	        System.out.println("The maximum element in the array is: " + maxElement);
	    }

	    public static int findMax(int[] array) {
	        // Initialize max with the first element of the array
	        int max = array[0];

	        // Iterate through the array
	        for (int i = 1; i < array.length; i++) {
	            // If the current element is greater than max, update max
	            if (array[i] > max) {
	                max = array[i];
	            }
	        }

	        // Return the maximum element
	        return max;
	    }

}
