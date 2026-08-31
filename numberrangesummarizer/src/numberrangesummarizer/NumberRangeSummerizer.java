package numberrangesummarizer;

import java.util.Collection;
import java.lang.Integer;



public class NumberRangeSummerizer {

	public static void main(String[] args) {
		
		
		Summerizer summerizer = new Summerizer();
		
		String input = "1,t3,6,7,8,2,13,14,15, 21,22,23,24,31";	
		
		Collection<Integer> numbers = summerizer.collect(input);
		String output = summerizer.summarizeCollection(numbers);
		
		//Output the numbers
		System.out.println(output);
		
		
	}

}
