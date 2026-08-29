package numberrangesummarizer;

import java.util.Collection;
import java.util.List;
import java.util.stream.*;
import java.lang.Integer;
import java.util.Arrays;



public class numberrangesummerizer {

	public static void main(String[] args) {
		
		String output;
		
		
		String input = "1,3,6,7,8,12,13,14,15,21,22,23,24,31";
		// expected output "1, 3, 6-8, 12-15, 21-24, 31"
		
		// collect the input and transform it into an array
		String[] inputChopped = input.split(",");
		List<Integer> numbers =  Arrays.stream(inputChopped)
										.map(n -> Integer.parseInt(n))
										.collect(Collectors.toList());
		
		int[] differences = IntStream.range(0,numbers.size() - 1)
				.map(n -> numbers.get(n+1) - numbers.get(n))
				.toArray();
								
		
		
		
		
		for (int num : differences) {
			System.out.println(num);
			
		}
	}

}
