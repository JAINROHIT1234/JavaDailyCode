package Day_9_Array;

public class HighestPrice {

	public static void main(String[] args) {

		String products[] = { "Laptop", "Iphone", "LCD", "Microwave", "Fridge", "AirConditioner" };
		int price[] = { 8000, 9000, 10000, 70000, 6550, 130000 };

		int maxPriceIndex = 0;

		for (int i = 1; i < price.length; i++) {
            
		     
			
			if (price[i] > price[maxPriceIndex]) {

				maxPriceIndex = i;

			}

		}

		System.out.println(products[maxPriceIndex] + " has the maximum Price which is : " + price[maxPriceIndex]);

	}

}
