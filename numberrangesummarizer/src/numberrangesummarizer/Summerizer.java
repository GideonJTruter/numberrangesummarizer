package numberrangesummarizer;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Summerizer implements NumberRangeSummarizerInterface{

	//Basic Constructor
	
	public Summerizer() {
		
	}
	
	public Collection<Integer> collect(String input) {
		// collect the input and transform it into an array
		String[] inputChopped = input.split(",");
		List<Integer> numbers =  Arrays.stream(inputChopped)
										.map(n -> Integer.parseInt(n))
										.collect(Collectors.toList());
		return numbers;
	}


	public String summarizeCollection(Collection<Integer> input) {
		
		
		//Test if an empty collection if passed and returns null
		if (input.isEmpty()) {
			return null;
		}
		
		//Transform the collection to an array for sorting and easy element selection
		int[] numbers = input.stream().mapToInt(num -> num.intValue()).toArray();
		
		int[] differences = IntStream.range(0,input.size() - 1)
				.map(n -> numbers[n+1] - numbers[n])
				.toArray();
		
		for (int num : differences) {
			System.out.println(num);
			
		}
		return null;
	}

}
