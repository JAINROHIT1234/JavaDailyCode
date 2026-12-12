package Day_8_Methods;

public class Methods {

	private static double calculateTotal(double price, int quantity) {

		double totalPrice;

		System.out.println("The Price of items is :" + price);

		System.out.println("The quantity of item is :" + quantity);

		totalPrice = price * quantity;

		return totalPrice;

	}

	public static void main(String args[]) {

		System.out.println("The Total Price of Items is " + Methods.calculateTotal(6000, 6));

	}

}
