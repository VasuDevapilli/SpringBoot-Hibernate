package logics;

public class Iteratations {
	public static void main(String[] args) {
		//for each
		int[] arr1= {40,50,50,60,20,10};
		
//		for(int num:arr1) {
//			System.out.println(num);
//		}
//		
//		//for loop
//		for(int i=0;i< arr1.length;i++) {
//			System.out.println(arr1[i]);
//		}
//		
//		//while
//		int i=0;
//		while(i<arr1.length) {
//			System.out.println(arr1[i]);
//			i++;
//		}
		//do while
		
		int i=0;
		do {
			System.out.println(arr1[i]);
			i++;
		}
		while(i<=arr1.length);
		}
	

}
