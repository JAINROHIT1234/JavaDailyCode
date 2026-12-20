package Day_58_Iterator;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

//Map does not have iterator() , so we have to convert Map entries to Set entries

public class IteratorOnMap {

	public static void main(String[] args) {

    Map<String , String> map = new HashMap <>();
    
    map.put("KAR", "BLR");
    map.put("MP", "BHL");
    map.put("UP", "LKN");
    map.put("RJ", "JIP");
    map.put("MH", "MUB");
    
    //Convert the map to set of Entries (Map --> Set--> apply iterator)
	// Interview Question --> Iterate on the Map 
    //Difference between Iterator and list Iterator 
    
    Set<Entry<String,String>> set = map.entrySet();
    
    //Entry is the combination of (Key,Value)
    
    //And there is Entry Class in which we get methods like getValue and getKeys so we  can 
    //get particular Entry.getKey() or Entry.getValue 
    
    Iterator <Entry<String, String>> itr = set.iterator();
    
    while(itr.hasNext()) {
    	
    	Entry<String,String> entry = itr.next();
    	System.out.println(entry.getKey() + "  :  " + entry.getValue());
    	
    }
    

	}

}
