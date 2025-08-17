package pratice;

public class FindMaxInArray {
	public static void main(String[] args) {
		
		int[]array = {3,7,6,8,9,10};
		
		int maxElement=findMax(array);
		System.out.println("The Max element in the array is: "+ maxElement);
	}
	
	public static int findMax(int []array) {
		int max =array[0];
		
		for(int i=1;i<array.length;i++) {
			
			if(array[i]>max) {
				max = array[i];
			}
		}
		return max;
		
	}

}
