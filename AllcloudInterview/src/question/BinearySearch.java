package question;
//How do you implement binary search to find an element in a sorted array?

public class BinearySearch {
	
	public static void main(String[] args) {
        int[] sortedArray = {1, 3, 5, 7, 9, 11, 13, 0,};
        int target = 7;
        
        int result = binarySearchIterative(sortedArray, target);
        
        if (result == -1) {
            System.out.println("Element not found in the array.");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
    
    public static int binarySearchIterative(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] == target) {
                return mid; // Target found
            }
            
            if (arr[mid] < target) {
                left = mid + 1; // Target is in the right half
            } else {
                right = mid - 1; // Target is in the left half
            }
        }
        
        return -1; // Target not found
    }

}
