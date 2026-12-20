package Day_58_Iterator;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.TreeSet;

public class IteratorOnLinkedHashSet {

	public static void main(String[] args) {
		
//		LinkedList<String> names = Arrays.asList("Rohit","Rudra","Abhishek","Vaidik");
		
		
		TreeSet<Integer>  digit = new TreeSet<>();
		
		digit.add(85);
		digit.add(74);
		digit.add(12);
		digit.add(01);
		digit.add(63);
		digit.add(99);
		
		Iterator<Integer> itr = digit.iterator();
		
		while(itr.hasNext()) {
			
			int element = itr.next();
			
			System.out.println(element);
			
		}
		
		
	}

}
