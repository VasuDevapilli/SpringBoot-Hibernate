package dsa;

public class Palindrome {
	public static void main(String[] args) {
		
		String st="vaasudeva";
		String ans="";
		
		for(int i=8;i>=0;i--) {
			ans= ans + st.charAt(i);
		}
		System.out.println(ans);
	}
	

}
