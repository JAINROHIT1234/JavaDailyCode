package Day_6;

public class CheckRange {

	public static void main(String[] args) {
		int range = Integer.parseInt(args[0]);

		if (range >= 10 && range < 50) {
			System.out.println("Good Speed");
		} else {
			System.out.println("Bike On Highway");
		}

	}

}
