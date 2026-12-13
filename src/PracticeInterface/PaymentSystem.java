package PracticeInterface;

/*Remember this rule
Static method   Static method     Direct call

Static method    Non-static method    Needs object

Non-static method   Static method      Direct call

Non-static method   Non-static method     Direct call

 * 
 * 
 * */

public interface PaymentSystem {

	void processPayment(double amount);

	default boolean IsvalidateAmount(double amount) {
		return validateAmount(amount);
	}

	private boolean validateAmount(double amount) {
		// return amount > 0;
		if (amount > 0) {
			return true;
		}
		return false;
	}

	public default void printReceipt() {
		System.out.println("Generate generic Receipt of Payment");
	}

	private static String showCompanyName() {

		return "Welcome On Rohit's Payment System";

	}

	public static void paymentRules() {

		System.out.println(showCompanyName());
		System.out.println("Amount Shouldn't be Negative");

	}

}
