package Day_21_Switch_cases;

public class Task {
	public static void main(String args[]) {
		String customerType = args[0];
		int amount = Integer.parseInt(args[1]);
		Task disc = new Task();
		double dis = disc.discount1(customerType, amount);
		System.out.println("Amount : " + amount);
		System.out.println("customerType :" + customerType);
		System.out.println("Discount : " + dis);
		System.out.println("Amount after the Discount :" + (amount - dis));

	}

	public double discount1(String customerType, int amount) {
		double discount = 0.00;
		if (amount > 1000) {
			switch (customerType) {
			case "Gold":
				discount = amount * 0.2;
				break;
			case "Silver":
				discount = amount * 0.1;
				break;
			case "regular":
				discount = amount * 0.05;
				break;
			default:
				System.out.println("Please Input valid type of customer");
			}
			if (discount > 2500) {
				discount = 2500;
			}

		}

		return discount;

	}

}
