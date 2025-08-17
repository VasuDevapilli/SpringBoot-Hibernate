package pratice;

public class FabinnacioSeries {
	
	public static void main(String[] args) {

	int n=10;
	int firstNumber=0;
	int secondNumber=1;
	System.out.println("The Fabinnacio series "+n+"terms");
	
	for(int i=1; i<=n;i++) {
		System.out.println(firstNumber+"");
		
		int nextNumber =firstNumber +secondNumber;
		firstNumber=secondNumber;
		secondNumber=nextNumber;
	}
}
}