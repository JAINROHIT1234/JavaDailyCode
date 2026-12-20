package Day_58_Iterator;

import java.util.List;
import java.util.Spliterator;

public class SplitIterator {
	
	       //Split-Iterator introduced in java 1.8 --> Divide the element into two parts and iterate separately
			//Itr1 + Itr2 method is trySplit();
			//Improve performance
	
	public static void main(String[] args) {
		
		List<String> list = List.of("Ram","Shyam","Ghanshyam","Ramesh","Suresh","Ganesh");
        
		
		
		Spliterator<String> sp = list.spliterator();
		
		System.out.println(sp.estimateSize());
		
		//spliterator gives Object of Spliterator <> type , here we have 6 elements
		
		Spliterator<String> sp2 = sp.trySplit();
		
		//From here trySplit() method divide the one list into two parts 
		//Now sp = 3
		// sp2 = 3
		
		System.out.println(sp.estimateSize());
		
		System.out.println(sp2.estimateSize());
		
	}

}
