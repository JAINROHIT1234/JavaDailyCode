package Day_59_Arrays_Static_Class;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class AsListAndUnmodifiable {

	public static void main(String[] args) {
		
		//1st
		
		ArrayList <String> list =new ArrayList<>();
		list.add("Banglore");
		list.add("Chandigarh");
		list.add("Indore");
		list.add("Bhopal");
		list.add("Kolkata");
		
		
		//2nd 
		
		List <String> list2 = Arrays.asList("Rohit","Harsh","Aman");// 3 elements
		
		//trying to modify it 
		//Interview question
		list2.set(2,"Mysore");
		
		System.out.println(list2);
		
		//Have you got unsupportedOperation Exception when we try to change list 
		
		List<String> unmodifiableList = Collections.unmodifiableList(list);
	    
		unmodifiableList.set(0, "Sagar");
		
		//Unmodifiable list allow you to read only the element , they don't even allow you to 
		//replace the element like asList()
		
		//Got unsupportedOperationException 
		
		
		
		
		

	}

}
