package Day_57_Revision_Of_Collection;

import java.util.HashMap;

public class ReturnOfMap {

	public static void main(String[] args) {

		HashMap<Integer, String> map = new HashMap<>();
		// Return null because before taking place there is nothing that why it is null
		System.out.println(map.put(101, "Rameshwaram Cafe"));
		// Similarly happen here
		System.out.println(map.put(102, "Vishnu Cafe"));
		System.out.println(map.put(103, "Udapi Cafe"));
		// But here we put duplicate value so key remain say and as we know put method
		// return various
		// stored values so "Rameshwaram Cafe" is there so here it returns "Rameshwaram
		// Cafe instead of null"
		System.out.println(map.put(101, "Rameshwaram Cafe"));

	}

}
