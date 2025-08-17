package flowofprogram;

import java.util.Scanner;

//Input currency in rupees and output in USD.
public class CurrencytoUsd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the rupess");
		double rs =sc.nextDouble();
		
		double usd=(rs/83.4586);
		System.out.println("The Usd in"+ usd);
		
	}
}
