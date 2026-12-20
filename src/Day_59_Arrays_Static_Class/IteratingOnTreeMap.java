package Day_59_Arrays_Static_Class;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;



public class IteratingOnTreeMap {

	public static void main(String[] args) {
		
		Map<String,Integer> rating = new TreeMap<>();
		rating.put("MP", 2);
		rating.put("UP", 3);
		rating.put("Haryana", 4);
		rating.put("Karnataka", 1);
		rating.put("Rajasthan", 2);
		
//		List<Map.Entry<String,Integer>> list = new ArrayList<>(rating.entrySet());
//		
//		for (Map.Entry<String, Integer> l : list) {
//			
//			System.out.println(l.getKey()  + " : " + l.getValue());
//			
//		}
		
		LinkedHashSet<Map.Entry<String,Integer>> set = (LinkedHashSet<Entry<String, Integer>>) rating.entrySet(); 
		
		forEach(Map.Entry<String,Integer> each : set){
			
			
			
			
		}
		
		

	}

}
