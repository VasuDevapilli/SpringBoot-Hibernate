package question;

//How do you find the average of numbers in a list?

import java.util.List;

public class AverageCalculator {
	   public static void main(String[] args) {
	        List<Integer> numbers = List.of(10, 20, 30, 40, 50,60,70); // Example list of numbers
	        
	        double average = calculateAverage(numbers);
	        System.out.println("The average is: " + average);
	        
	    }

	    public static double calculateAverage(List<Integer> numbers) {
	        if (numbers == null || numbers.isEmpty()) {
	            throw new IllegalArgumentException("The list cannot be null or empty");
	        }

	        int sum = 0;
	        for (int number : numbers) {
	            sum += number;
	        }

	        return (double) sum / numbers.size();
	    }

}
