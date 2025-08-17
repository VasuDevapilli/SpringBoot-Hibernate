package logics;

public class PerfectNumber {
	
	public static void perfect(int num) {
		int sum=0;
		for(int i=1;i<num;i++) {
			if(num%i==0) {
				sum= sum+i;
			}
		}
		
		if(sum==num) {
			System.out.println("Perfect number");
		}
		else {
			System.out.println("Not perfect number");
		}
	}
	
	public static void main(String[] args) {
         perfect(496);
	}

}
