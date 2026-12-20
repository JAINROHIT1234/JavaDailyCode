package Day_58_Iterator;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class IterateOnList {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(52, 36, 74, 85, 96, 12, 47);
		
		list.add(12);
		
		System.out.println(list);

		Iterator<Integer> itr = list.iterator();

		while (itr.hasNext()) {

			int value = itr.next();

			System.out.println(value);

		}
	}

}
