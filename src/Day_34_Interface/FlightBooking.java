package Day_34_Interface;

public class FlightBooking implements IDiscount{
	
	public int calculateDiscount(int amount , int rate) {
		
		int finalFare =  amount - amount* rate/100;
		
		return finalFare;
		
	}
	
	 public void calculateDiscountTax(int taxAmount , int rate ) {
		 
		 
		 System.out.println("FlightBooking.calculateDiscountTax()");
		 
	 }

}
