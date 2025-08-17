package dsa;

public class Arr3 {
	
	public static void main(String[] args) {
		int varb[]= {5,6,4,9,8,7,12,15,21,24};
		int arr=0;
		
		for(int i=0;i<varb.length;i++) {
			int temp=varb[i];
			if(temp%2 == 0) {
				arr++;
			}
		}
		System.out.println("Number divsable by 2 is " + arr);
	}

}
