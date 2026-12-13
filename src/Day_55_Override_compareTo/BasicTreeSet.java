/*
 * Q1. Automatic Sorting

Create a TreeSet and insert:
50, 10, 30, 20, 40, 10, 30


Requirements:
- Print all elements.
- Print the size.
- Explain why duplicates are removed.
- Explain why the output is sorted.
 * */
package Day_55_Override_compareTo;

import java.util.TreeSet;

public class BasicTreeSet {

	public static void main(String[] args) {
	  
		TreeSet<Integer> digit = new TreeSet<>();
		
		digit.add(50);
		digit.add(10);
		digit.add(30);
		digit.add(20);
		digit.add(40);
		digit.add(10);
		digit.add(30);
		
		System.out.println(digit);
		System.out.println(digit.size());
		

	}

}
