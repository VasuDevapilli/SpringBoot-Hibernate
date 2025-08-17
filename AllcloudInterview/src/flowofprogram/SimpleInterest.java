package flowofprogram;
//Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest
import java.util.Scanner;

public class SimpleInterest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the price");
		int price =sc.nextInt();
		System.out.println("Enter the time");
		int time =sc.nextInt();
		System.out.println("Enter the rate");
		int rate =sc.nextInt();
		
		int intrest =(price*time*rate)/3;
		
		System.out.println("The intrest is "+intrest);
	}

}
