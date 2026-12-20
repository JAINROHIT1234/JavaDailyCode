package Day_58_Iterator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

public class LinkedHashSetIterator {

	public static void main(String[] args) {
		
		LinkedHashSet <Student> set = new LinkedHashSet<>
		(Arrays.asList(new Student("Rohit",102),new Student("Aman",103),new Student("Aasif",108),new Student("Rudra",110)));
		
//		Iterator<>
		
		ArrayList<String> list = new ArrayList(Arrays.asList("gss","jdyd","hdud","rade","hsja"));
//		
//		System.out.println(set);
//		set.add(new Student("Amar",520));
//		System.out.println(set);
		
		list.add("tdgdy");
		System.out.println(list);
		
		Iterator<String> itr = list.iterator();
		
		while(itr.hasNext()) {
			
			String code = itr.next();
			
			System.out.println(code);
			
		}
//		
	}

}
