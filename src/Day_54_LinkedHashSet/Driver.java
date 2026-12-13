package Day_54_LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver {

	// The decimal ASCII value for 0 is 48, a is 97, b is 98,
	// and uppercase A through Z runs from 65 to 90
	
	public static void main(String[] args) {
		
		Set<String> cities = new LinkedHashSet<>();
		cities.add("BLR");
		cities.add("Delhi");
		cities.add("GGN");
		cities.add("CHD");
		cities.add("INDORE");
		cities.add("Delhi");
		cities.add("BLR");
		cities.add("JAMMU");
		
		System.out.println(cities);

	}

}
