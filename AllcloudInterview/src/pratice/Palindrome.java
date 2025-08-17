package pratice;

import java.util.Scanner;

public class Palindrome {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num =sc.nextInt();
		int backup=num;
		int rev=0;
		
		while(num>0) {
			rev =rev*10+ num%10;
			num=num/10;
		}
		if(rev==backup) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not palindrome");
		}
	}

}
