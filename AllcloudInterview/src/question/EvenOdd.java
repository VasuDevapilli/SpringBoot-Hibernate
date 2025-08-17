package question;

//How do you check if an integer is even or odd?


public class EvenOdd {
	  public static void main(String[] args) {
	        int number = 25; // Example number to check
	        
	        if (isEven(number)) {
	            System.out.println(number + " is even.");
	        } else {
	            System.out.println(number + " is odd.");
	        }
	    }

	    public static boolean isEven(int number) {
	        return number % 2 == 0;
	    }


}
