package Day_59_Arrays_Static_Class;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetAsList {

	public static void main(String[] args) {
	            
		Set<Double> set = new HashSet<>(Arrays.asList(85000.00,74000.00,96000.00,38000.00));
		
		Iterator<Double> salary = set.iterator();
		
		while(salary.hasNext()) {
			
			Double s = salary.next();
			
			System.out.println(s);
			
		}

	}

}
