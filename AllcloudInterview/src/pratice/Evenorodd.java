package pratice;

public class Evenorodd {
public static void main(String[] args) {
	

	int num=16;
	
	if(numbercheck(num)) {
		System.out.println("the Number is even");
		}
	else {
		System.out.println("the number is odd");
	}
}

public static boolean numbercheck(int num) {
	return num%2==0;
	
}
}