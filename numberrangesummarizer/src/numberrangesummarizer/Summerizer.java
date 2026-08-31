package numberrangesummarizer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;


/**
 * Summarizes a list of integers into groups for which they are sequential,
 * 
 * @author Gideon TRuter
 * @version 1.0
 * @since 2026-08-31
 */


public class Summerizer implements NumberRangeSummarizerInterface {

	// Basic Constructor

	public Summerizer() {

	}

	public Collection<Integer> collect(String input) {
		// Check for empty string
		if (input == null) {
			return null;
		}
		if (input.isEmpty() || input.isEmpty()) {
			return null;
		}

		// collect the input and transform it into an array
		String[] inputChopped = input.split(",");
		
//		for (String test : inputChopped) {
//			System.out.println(test);
//		}
		
		// Validation : Check only for numbers
		for (String value : inputChopped) {
			if (!value.strip().matches("^[0-9]+$")) {
				throw new IllegalArgumentException(
						"The collect method only works on strings that contain only comma seperated integers.");
			}
		}
		
		//Single digit
		if (inputChopped.length == 1) {
			List<Integer> out = new ArrayList<Integer>();
			out.add(Integer.parseInt(inputChopped[0].strip()));
			return out;
		}
		
		List<Integer> numbers = Arrays.stream(inputChopped).map(n -> Integer.parseInt(n.strip()))
				.collect(Collectors.toList());
		
		
		
		
		return numbers;
	}

	public String summarizeCollection(Collection<Integer> input) {

		// Check for empty string
		if (input == null) {
			return "";
		}
		if (input.isEmpty()) {
			return "";
		}
		


		// Output string;
		List<String> elements = new ArrayList<String>();

		// Transform the collection to an array for sorting and easy element selection
		int[] numbers = input.stream().mapToInt(num -> num.intValue()).distinct().toArray();
		// Make sure the numbers are sorted
		Arrays.sort(numbers);
		
		//Single digit
		if (numbers.length == 1) {
			return String.valueOf(numbers[0]);
		}

		int low = numbers[0];
		int high = 0;
		boolean single = true;

		for (int i = 1; i < numbers.length; i++) {

			int previous = numbers[i - 1];
			int current = numbers[i];

			if (current - previous == 1) {
				high = current;
				single = false;
				// End case
				if (i == (numbers.length - 1)) {
					elements.add(low + "-" + high);
				}
			} else {

				elements.add(single ? String.valueOf(low) : low + "-" + high);
				// Reset state and move the low index forward
				single = true;
				low = numbers[i];
				// End case
				if (i == (numbers.length - 1)) {
					elements.add(String.valueOf(low));
				}

			}
		}

		return String.join(", ", elements);
	}

}
