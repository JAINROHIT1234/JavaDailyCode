package Day_59_Arrays_Static_Class;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class IteratorOnMap {

	public static void main(String[] args) {

		Map<String, Double> student = new HashMap<>();
		student.put("Suresh", 90.0);
		student.put("Rudra", 70.0);
		student.put("Kapil", 80.0);
		student.put("Sidharth", 57.0);
		student.put("Mohit", 88.0);

		Set<String> names = student.keySet();
		Iterator<String> n = names.iterator();
		while (n.hasNext()) {

			String naam = n.next();
			System.out.println(naam);

		}

		Collection<Double> marks = student.values();

		Iterator<Double> m = marks.iterator();

		while (m.hasNext()) {

			Double score = m.next();
			System.out.println(score);

		}
		
		
		   Set<Map.Entry<String,Double>> keyValue = student.entrySet();

             for (Map.Entry<String, Double> jodi : keyValue) {
				
            	 Map.Entry<String, Double> dono = jodi;
            	 
            	 System.out.println(dono.getKey() + " : " + dono.getValue());
            	 
			}
		   
		   
		   
	}

}
