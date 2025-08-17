package logics;

import java.util.Scanner;

public class Evenorodd {
	
	public static boolean isEvenorOdd(int num) {
		if(num%2==0) {
			return true;
		}else
		 return false;}
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number");
		boolean var =isEvenorOdd(sc.nextInt());
		if(var) {
			System.out.println("Even number");
		}
		else {
			System.out.println("Odd number");
		}
		
	}

}
