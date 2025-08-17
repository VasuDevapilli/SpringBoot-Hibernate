package dsa;

public class Array {
	
	public static void main(String[] args) {
		int arr []= {0,2,1,3,8,5,1,1,4,1,4,8,1};
		int count =0;
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]==1) {
				count++;
			}
			
		}
		System.out.println("The number 1 appears " + count + " times in the array.");
	}

}
