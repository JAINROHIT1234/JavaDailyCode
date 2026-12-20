package Day_58_Iterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetIterator {

	public static void main(String[] args) {

      Set<String> products = new HashSet<>();
		
      products.add("Iphone11");
      products.add("Iphone13");
      products.add("Iphone12");
      products.add("Iphone14");
      products.add("Iphone15");
      
      // iterate - Iterator
      
     // forEach loop provides you a more functionality like in set we do not have 
     //index so helpful in that condition , If we using Iterator so we can remove element without 
      //getting exception 
      
      Iterator<String> itr = products.iterator();
      
      while(itr.hasNext()) {
    	  
    	  String prod = itr.next();
    	  
    	  System.out.println(prod);
    	  
    	  
      }
      

	}

}
