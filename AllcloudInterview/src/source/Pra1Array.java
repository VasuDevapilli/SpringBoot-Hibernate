package source;

public class Pra1Array {
	
	public static void main(String[] args) {
		 int ar[]= {1,5,1,4,1,8,1,5,4,1};
		 int count =0;
		 
		 int i=0;
		 while(i<ar.length) {
			 if(ar[i]==1) {
				 count++;
			 }
			 i++;
		 }
		 System.out.println(count);
	}

}
