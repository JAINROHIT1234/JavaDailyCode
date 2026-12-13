package Day_36_static_method_in_Interface;

public class FlightBooking implements IBooking {

	
	//Here we use static method with writing whole code again
	
	public void printTicket(String path, String contents) {
		
		IBooking.printTicket(" ", " ");
		
		
	}

	@Override
	public void book() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void cancelBooking() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void checkStatus() {
		// TODO Auto-generated method stub
		
	}
	
}
