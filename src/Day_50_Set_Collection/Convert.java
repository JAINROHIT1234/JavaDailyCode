package Day_50_Set_Collection;

import java.util.ArrayList;
import java.util.HashSet;

public class Convert {

	public static void main(String[] args) {

		ArrayList<Integer> n = new ArrayList<>();

		n.add(10);
		n.add(20);
		n.add(30);
		n.add(10);
		n.add(40);
		n.add(50);
		n.add(30);
		System.out.println(n);

		HashSet<Integer> s = new HashSet<>();

		for (Integer newList : n) {

			s.add(newList);

		}

		System.out.println(s);

	}

}
