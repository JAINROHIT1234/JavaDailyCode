package Day_59_Arrays_Static_Class;

import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/*
 * ConcurrentHashMap Java ka ek thread-safe Map implementation hai jo 
 * java.util.concurrent package mein aata hai. Iska use tab hota hai jab ek 
 * hi samay par multiple threads ek hi Map se data read ya update kar rahe hon, 
 * bina kisi error (ConcurrentModificationException) ya data corruption ke.
 * 
 * */

public class ConCurrentHashMap59 {

	public static void main(String[] args) {
		 
		
		Map<Integer,String> map = new ConcurrentHashMap();
        
		map.put(1, "Cricket");
		map.put(2, "FootBall");
		map.put(3, "Hockey");
		map.put(4, "BollyBall");
		map.put(5, "BasketBall");
		
	    
		System.out.println(map);
		
		Set<Map.Entry<Integer,String>> set = map.entrySet();
		
		Iterator<Entry<Integer,String>> itr = set.iterator();
		  
		while(itr.hasNext()) {
			
			Entry<Integer,String> entry = itr.next();
			//Treat key and value as a single Entry 
			System.out.println(entry);
			
			map.put(6, "Kabaddi");
			
			map.remove(4);
			
			boolean a = map.containsKey(8);
			
			System.out.println(a);
			
			System.out.println(map.size());
			
		}
		
        
	}

}
