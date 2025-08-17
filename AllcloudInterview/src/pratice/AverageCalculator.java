package pratice;

import java.util.List;

public class AverageCalculator {
	
	public static void main(String[] args) {
		
		List<Integer> numbers= List.of(50,20,60,80,56);
		
		double average =calculateAverage(numbers);
		System.out.println("the average of :"+average);
		
		
	}
	
	public static double calculateAverage(List<Integer> numbers){
		if(numbers==null || numbers.isEmpty()) {
			throw new IllegalArgumentException("The list connt be null or empty");
		}
		
		int sum=0;
		for(int number:numbers) {
			sum+=number;
		}
		
		return sum/numbers.size();
		
	}

}
