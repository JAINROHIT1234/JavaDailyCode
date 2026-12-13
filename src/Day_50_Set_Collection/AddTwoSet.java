/*
 * Q6. Find Unique Elements

Do Sets banao:
set1 = [10, 20, 30, 40]
set2 = [30, 40, 50, 60]


Task:

Dono Sets ko combine karo, lekin common elements ko remove kar do.

Expected result:
[10, 20, 50, 60]


Hint: addAll() and removeAll().

 * */
package Day_50_Set_Collection;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class AddTwoSet {

	public static void main(String[] args) {
		
		
		Set<Integer> set1 = new HashSet<>(Arrays.asList(10,20,30,40,50));
		Set<Integer> set2 = new HashSet<>(Arrays.asList(40,50,60,70,80));
		
		set1.addAll(set2);
		
		System.out.println("Total Elements : " + set1);
		
		set1.removeAll(set2);
		
		System.out.println(set1);

	}

}
