package question;

//How do you reverse an array?

public class ReversArray {

	  public static void main(String[] args) {
	        int[] array = {1, 2, 3, 4, 5, 6};
	        
	        System.out.println("Original array:");
	        printArray(array);
	        
	        reverseArray(array);
	        
	        System.out.println("Reversed array:");
	        printArray(array);
	    }

	    public static void reverseArray(int[] array) {
	        int start = 0;
	        int end = array.length - 1;
	        
	        while (start < end) {
	            // Swap elements at start and end
	            int temp = array[start];
	            array[start] = array[end];
	            array[end] = temp;
	            
	            // Move pointers
	            start++;
	            end--;
	        }
	    }

	    public static void printArray(int[] array) {
	        for (int i : array) {
	            System.out.print(i + " ");
	        }
	        System.out.println();
	    }
}
