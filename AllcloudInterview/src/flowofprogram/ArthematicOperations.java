package flowofprogram;

import java.util.Scanner;

//Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)
public class ArthematicOperations {
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number 1");
		int num1 =sc.nextInt();
		System.out.println("Enter the number 2");
		int num2 =sc.nextInt();
		
		System.out.println("The Addition operation");
		int add=num1+num2;
		System.out.println("The value is"+ add);
		
		System.out.println("The Subtration operation");
		int sub=num1-num2;
		System.out.println("The value is"+ sub);
		
		System.out.println("The Multiplication operation");
		int mul=num1*num2;
		System.out.println("The value is"+ mul);
		
		System.out.println("The Division operation");
		int div=num1/num2;
		System.out.println("The value is"+ div);
		
	}

}
