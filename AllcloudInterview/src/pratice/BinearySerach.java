package pratice;

public class BinearySerach {
	
	public static void main(String[] args) {
		int[] sortedArray= {1,3,5,7,9,11,13};
		int target = 9;
		
		int index =binearySerachIntivative(sortedArray, target);
		
		if(index==-1) {
			System.out.println("Element not Found in array");
		}
		else {
			System.out.println("Element found in Array"+index);
		}
	}
	
	

	public static int binearySerachIntivative(int[] arr,int target){
		int left=0;
		int right=arr.length-1;
		
		while(left<=right) {
			int mid=left +(right-left/2);
			
			if(arr[mid]==target) {
				return mid;
			}
			if(arr[mid]<target) {
				left =mid+1;
			}else {
				right =mid-1;
			}
		}
		return -1;
	}

}
