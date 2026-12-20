package Day_58_Iterator;

import java.util.Arrays;
import java.util.List;

public class AslistMeArray {

	public static void main(String[] args) {

		Integer salary[] = new Integer[5];
		salary[0] = 10000;
		salary[1] = 12000;
		salary[2] = 18000;
		salary[3] = 22000;
		salary[4] = 50000;

		Integer[] city = { 001, 002, 003, 004, 005 };
		
        // Sirf ek hi Array[] pass kar sakte hai 
		
		List<Integer> list = Arrays.asList(city);

		System.out.println(list);
		
		
		
		
		

	}

}
