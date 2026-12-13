package Day_51_Set_Internal_Working;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class FindDuplicate {

	public static void main(String[] args) {

		ArrayList<Integer> numbers = new ArrayList<Integer>(Arrays.asList(10, 30, 20, 30, 40, 20, 50, 60, 10));

		HashSet<Integer> unique = new HashSet<>();

		HashSet<Integer> duplicate = new HashSet<>();

		for (int n : numbers) {

			if (!numbers.contains(n)) {

				unique.add(n);

			} else {

				duplicate.add(n);

			}

		}

		System.out.println(unique);
		System.out.println(duplicate);

	}
}
