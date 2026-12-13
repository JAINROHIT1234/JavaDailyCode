package Day_34_Interface;

public class MainOfIDiscount {
	
	public static void main(String args[]) {
		
		IDiscount discount = new FlightBooking();
		
		int result = discount.calculateDiscount(200,10);
		
		System.out.println(result);
		
	}
	

}
