package pratice;

public class MatchingInterger {

	public static void main(String[] args) {
		int[]array = {1,2,2,3,5,6,4,5,5};
		int target =2;
		int totalSum=0;
		
		for (int i=0;i<array.length;i++) {
			if(array[i]==target) {
				totalSum += array[i] ;
			}
		}
		System.out.println("Total Sum of all element: "+ totalSum);
	}
}
