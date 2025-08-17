package pratice;

public class CharCount {
	
	public static void main(String[] args) {
		String cha="Vasudeva45";
		char target='a';
		
		int count = countOccurrences ( cha, target);
		System.out.println(count);
		
		
	}
	
	public static int countOccurrences (String cha,char target) {
		
		int count=0;
		
		for(int i=1;i<cha.length();i++) {
			if(cha.charAt(i)==target) {
				count++;
			}
		}
		return count;
		
	}

}
