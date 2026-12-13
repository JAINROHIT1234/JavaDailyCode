package Day_35_Default_Method_In_Interface;

public class FlightBooking implements IBooking{

	@Override
	public void book() {
		// TODO Auto-generated method stub
		System.out.println("FlightBooking.book()");
		
	}

	@Override
	public void cancelBooking() {
		// TODO Auto-generated method stub
		System.out.println("FlightBooking.cancelBooking()");
		
	}

	@Override
	public void checkStatus() {
		// TODO Auto-generated method stub
		System.out.println("FlightBooking.checkStatus()");
		
	}

}
