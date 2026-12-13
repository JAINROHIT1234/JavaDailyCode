package Day_43_finally_Block;

public class DiscountCalc {

	public static void main(String[] args) {

		DiscountCalc dc = new DiscountCalc();
		System.out.println(dc.calcDiscount(1000, 0));

	}

	private int calcDiscount(int price, int disc) {
		int finalPrice = 0;
		try {
			finalPrice = price - (price * disc / 100);
			System.out.println(finalPrice);
			return finalPrice;// If we return finalPrice from here , program executed and stop here in this
								// return statement
		} catch (Exception e) {
			System.out.println("No Discount in this items");
		} finally {
			finalPrice = 1100;// After we declare finalPrice variable here , and return from finally block ,
								// here variables override
			// previous return statement,only redeclaration do not override this block , if
			// you want to override we need to return also
			// that statement
			return finalPrice;
			//There ia a strong probability to ask question from here in interview 
		}

	}

}
