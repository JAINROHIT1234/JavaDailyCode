package Day_52_Set_Rehashing_Resizing;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Practice {

	public static void main(String[] args) {

		HashSet<String> str = new HashSet<>();

		str.add("Rj");
		str.add("Mj");
		str.add("Raj");
		str.add("Rhit");
		str.add("Rahul");
		str.add("Rajat");
        
		System.out.println(str);
		
		ArrayList<Integer> n = new ArrayList<>(Arrays.asList(52, 78, 96, 46, 37, 12, 12, 78, 46));

		HashSet<Integer> num = new HashSet<>();

		for (int i : n) {

			num.add(i);

		}
		
		System.out.println(num);

	}

}
