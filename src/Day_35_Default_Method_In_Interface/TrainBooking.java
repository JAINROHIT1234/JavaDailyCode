package Day_35_Default_Method_In_Interface;

public class TrainBooking implements IBooking{

	@Override
	public void book() {
		// TODO Auto-generated method stub
		System.out.println("TrainBooking.book()");
	}

	@Override
	public void cancelBooking() {
		// TODO Auto-generated method stub
		System.out.println("TrainBooking.cancelBooking()");
	}

	@Override
	public void checkStatus() {
		// TODO Auto-generated method stub
		System.out.println("TrainBooking.checkStatus()");
		
	}
	
	public void autoUpgrade() {
	
		System.out.println("TrainBooking.autoUpgrade().... Seat Updated");
		
	}

}
