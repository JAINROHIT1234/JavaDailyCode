/*
 *Q2. Product Price Management

Create a HashMap containing product IDs and their prices.

Requirements:
- Add 5 products.
- Update the price of an existing product.
- Retrieve the price of a product.
- Use getOrDefault() for an unavailable product.
- Print all products and prices.
 * 
 * */
package Day_56_Map_Intro;

import java.util.HashMap;
import java.util.Map;

public class ProductPrice {

	public static void main(String[] args) {

		Map<String, Double> productPr = new HashMap<>();

		productPr.put("P201", 2000.0);
		productPr.put("P301", 3300.0);
		productPr.put("P401", 2550.0);
		productPr.put("P501", 4000.0);
		productPr.put("P601", 9200.0);

		System.out.println(productPr);
		//use replace() pehle wala remove naya value add
		System.out.println(productPr.replace("P601", 9200.0, 3800.0));
		System.out.println(productPr.get("P201"));
		System.out.println(productPr.get("P601"));
		// Ydi key maujood hai toh uski value , nhi hai key toh default value 
		System.out.println(productPr.getOrDefault("P401", 00.00));
		System.out.println(productPr.getOrDefault("P701", 00.00));
		
		System.out.println(productPr);
	}

}
