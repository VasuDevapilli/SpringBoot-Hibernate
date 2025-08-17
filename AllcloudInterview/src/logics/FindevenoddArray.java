package logics;

public class FindevenoddArray {
	
	public static void evenOrodd(int[] arr) {
		
		for(int element:arr) {
			if(element %2==0) {
				System.out.println("Prime number"+ element);
			}
			else {
				System.out.println("Odd number "+ element);
			}
		}
		
	}
	
	public static void main(String[] args) {
		int[] arr= {10,20,5,6,4,1};
		evenOrodd(arr);
	}

}
