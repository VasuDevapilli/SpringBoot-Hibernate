package logics;

public class PrimeNumber {
	
	public static void main(String[] args) {
		int num=7;
		boolean flag =true;
		if(num<1) {
			System.out.println("Not prime number");
		}else {
			for(int i=2;i<num;i++) {
				if(num % i== 0) {
					flag= false;
					break;
				}
			}
		}
		if(!flag) {
			System.out.println("Not a prime");
		}
		else {
			System.out.println("Prime number");
		}
		
	}

}
