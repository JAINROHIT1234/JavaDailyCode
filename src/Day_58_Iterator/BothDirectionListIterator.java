package Day_58_Iterator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class BothDirectionListIterator {

	public static void main(String[] args) {

		// List Iterator Moves in Both Direction and Only we can implement on List

		List<String> names = new ArrayList<>(Arrays.asList("Rohit", "Sneha", "Prateek", "Shruti", "Anuska"));

		ListIterator<String> s = names.listIterator();
		
		//List iterator provide functionality to move forward as well backward direction 
		//provide previous() and hasPrevious() methods
		//support add()/remove()/set() method 

		while (s.hasNext()) {
			String name = s.next();
			
			if (name.equals("Shruti")) {
				s.set("Kapil"); // replace "Shruti"
			
			}
			s.add("Amaan"); // add element in the list 
			s.add("Amaan");
			s.add("Amaan");
			s.add("Amaan");
			
			s.remove();

			
			
		}

		while (s.hasPrevious()) {

			System.out.println(s.previous());//reverse traversal

		}

	}

}
