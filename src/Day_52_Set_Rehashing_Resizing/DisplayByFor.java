/*
 * Q1. Create and Display a HashSet
- Ek HashSet banao jo Integer values store kare.
- Usmein 5 numbers add karo.
- Sabhi elements print karo using for-each loop.
 * */
package Day_52_Set_Rehashing_Resizing;

import java.util.HashSet;

public class DisplayByFor {

	public static void main(String[] args) {

		HashSet<Integer> num = new HashSet<>();

		num.add(85);
		num.add(86);
		num.add(90);
		num.add(123);
		num.add(78459);

		for (Integer n : num) {

			System.out.println(n);

		}

	}

}
