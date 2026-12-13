/*
 * Q3. Search an Element

Ek HashSet banao:
10, 20, 30, 40, 50


User se ek number input lo.
- Agar number present hai toh Element Found print karo.
- Otherwise Element Not Found print karo.
contains() method use karna hai.
 * */
package Day_50_Set_Collection;

import java.util.HashSet;
import java.util.Scanner;

public class SearchElement {

	public static void main(String[] args) {

		HashSet<Integer> element = new HashSet<>();

		element.add(10);
		element.add(20);
		element.add(30);
		element.add(40);
		element.add(50);
		System.out.println(element);

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Eelement You want to Search : ");

		int n = sc.nextInt();

		for (Integer i : element) {

			if (element.contains(n)) {
				System.out.println("Element Found !! ");
			} else {
				System.out.println("Element Not Found !! ");
			}

		}

	}

}
