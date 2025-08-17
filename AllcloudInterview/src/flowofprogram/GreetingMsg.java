package flowofprogram;

//Take name as input and print a greeting message for that particular name.

import java.util.Scanner;

public class GreetingMsg {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the name");
		String msg =sc.next();
		
		System.out.println("Goodmorning "+msg);
	}
}
