package Day_54_LinkedHashSet;

import java.util.LinkedHashSet;

public class IphoneModels {

	public static void main(String[] args) {

		LinkedHashSet<String> iphones = new LinkedHashSet<>();

		iphones.add("Iphone10");
		iphones.add("Iphone11");
		iphones.add("Iphone12");
		iphones.add("Iphone13");
		iphones.add("Iphone14");
		iphones.add("Iphone15");

		System.out.println(iphones);
		iphones.add(null);

		// Null will be thrown at last because in LinkedHashSet LinkedList is being used
		// for
		// maintaining the insertion order and all nodes are connected with eacj other
		// throw references
		// and in null element there is nothing that's why it is thrown at last

		iphones.addFirst("Iphone8");
		iphones.addFirst("Iphone9");

		System.out.println(iphones.contains("Iphone18"));
		System.out.println(iphones.add("Iphone9"));
		iphones.add(null);
		for (String p : iphones) {

			System.out.println(p);

		}

	}

}
