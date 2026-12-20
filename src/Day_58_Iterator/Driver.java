package Day_58_Iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver {

	public static void main(String[] args) {

		List<String> list = new ArrayList<>();

		list.add("Mumbai");
		list.add("Delhi");
		list.add("Ahmedabad");
		list.add("Shimla");
		list.add("Chandigarh");
		list.add("Nasik");
		list.add("Indore");

		// Here hasNext() method just check is there any element ahead or not
		// ,if present it gives true otherwise it gives false
		
		//next() method gves you the values in which the cursor is  present and move the cursor to another 
		//or next element and Iterator on moves in forward direction  

		Iterator<String> itr = list.iterator();

		while (itr.hasNext()) { // Check if next element is available or not --> forward direction

			String city = itr.next(); // getting the element
			System.out.println(city);

		}

	}

}
