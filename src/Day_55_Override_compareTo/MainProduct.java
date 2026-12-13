package Day_55_Override_compareTo;

import java.util.Set;
import java.util.TreeSet;

public class MainProduct {

	public static void main(String[] args) {
		
		Product p1 = new Product("Biscuit","Grocery");
		Product p2 = new Product("Milk","Grocery");
		Product p7 = new Product("Milk","Grocery");
		Product p3 = new Product("OliveOil","Grocery");
		Product p4 = new Product("Flour","Grocery");
		Product p5 = new Product("Vegetable","Grocery");
		
		Set<Product> grocery = new TreeSet<Product>();
		
		grocery.add(p1);
		grocery.add(p2);
		grocery.add(p3);
		grocery.add(p4);
		grocery.add(p5);
		grocery.add(p7);;
		
		System.out.println(grocery);
		
		
		
	}

}
