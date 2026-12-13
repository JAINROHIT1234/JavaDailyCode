package Day_34_Interface;

public class BusBooking implements IDiscount{

	@Override
	public int  calculateDiscount(int amount, int rate) {
		
		System.out.println("NO DISCOUNT APPLY");
		
		return amount;
	}

	@Override
	public void calculateDiscountTax(int taxAmount, int rate) {
		// TODO Auto-generated method stub
		
		System.out.println("BusBooking.calculateDiscountTax()");
		
	}

}
