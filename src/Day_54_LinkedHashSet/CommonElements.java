package Day_54_LinkedHashSet;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class CommonElements {

	public static void main(String[] args) {
		
		Set<Integer> linkedset = new LinkedHashSet<>(Arrays.asList(10,20,85,60,73,41,30));
		Set<Integer> linkedset2 = new LinkedHashSet<>(Arrays.asList(10,20,88,24,65,74,30));
		
		Set<Integer> firstcopy = linkedset;
		Set<Integer> secCopy = linkedset2;
		
		System.out.println(firstcopy.retainAll(secCopy));
		System.out.println(firstcopy);
		System.out.println(secCopy.removeAll(firstcopy));
		System.out.println(secCopy);

	}

}
