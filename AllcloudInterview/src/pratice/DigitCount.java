package pratice;

public class DigitCount {

	public static void main(String[] args) {

	String str ="655vasudeva995468";
	
	int count =digitCountNumber(str);
	System.out.println("The number of digits in the string:"+count);
	}
	public static int digitCountNumber(String str) {
		int count=0;
		
		for(int i=1;i<str.length();i++) {
			if(Character.isDigit(str.charAt(i))) {
				count++;
			}
		}
		return count;
			
	}
}
