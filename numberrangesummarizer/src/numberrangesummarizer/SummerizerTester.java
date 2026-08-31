package numberrangesummarizer;


import static org.junit.jupiter.api.Assertions.*;

import java.util.Collection;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

class SummerizerTester {

	Summerizer summerizer = new Summerizer();
	
	
	@Test
	void simpleTest() {
		// * Sample Input: "1,3,6,7,8,12,13,14,15,21,22,23,24,31"
		// * Result: "1, 3, 6-8, 12-15, 21-24, 31"
		
		String input = "1,3,6,7,8,12,13,14,15,21,22,23,24,31";	
		
		Collection<Integer> numbers = summerizer.collect(input);
		String output = summerizer.summarizeCollection(numbers);
		
		assertEquals("1, 3, 6-8, 12-15, 21-24, 31", output );
	}
	@Test
	void emptyTest() {
		// If there are no numbers to sort return an empty string
		String input = "";	
		
		Collection<Integer> numbers = summerizer.collect(input);
		String output = summerizer.summarizeCollection(numbers);
		
		assertEquals("",output);
	}
	@Test
	void emptyStringCollect() {
		String input = "";	
		
		// if there are no numbers to sort return null to potentially throw an error somewhere to catch an error early.
		Collection<Integer> numbers = summerizer.collect(input);
		
		assertEquals(null,numbers);
	}
	@Test
	void emptyListTest() {
		// An empty list should return an empty string

		List<Integer> numbers = new ArrayList<Integer>();
		String output = summerizer.summarizeCollection(numbers);
		
		assertEquals("",output);
	}
	@Test
	void singleTest() {
		String input = "1";	
		Collection<Integer> numbers = summerizer.collect(input);
		String output = summerizer.summarizeCollection(numbers);
		
		assertEquals("1", output);
	}
	
	@Test
	void RepeatedNumbers() {
		String input = "1,1,1,7,1,1,1,1,22,1,4,6,4,8,4,8,6,4";	
		Collection<Integer> numbers = summerizer.collect(input);
		String output = summerizer.summarizeCollection(numbers);
		assertEquals("1, 4, 6-8, 22", output);
	}

	

}
