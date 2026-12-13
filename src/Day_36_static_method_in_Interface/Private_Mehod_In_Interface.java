package Day_36_static_method_in_Interface;

public interface Private_Mehod_In_Interface {
	
	public default void autoUpgrade() {
		//500 lines(Checking status,Connecting with Database(25 lines),Upgrading)
		connectToDatabase(); // Save space of 25 lines in memory
		System.out.println("Private_Mehod_In_Interface.autoUpgrade()");
		
	}
	
	public default void sendNotification() {
		
		//200 lines (Connecting with database(25 lines), get user details and send notification
		connectToDatabase(); // Here also save 25 lines of space in memory 
		System.out.println("Private_Mehod_In_Interface.sendNotification()");
		
		
	}
	
	//For avoiding Duplicacy in default method , Java 9 introduced private method also 
	
	private void connectToDatabase() {
		//That 25 lines of code which is common in autograde() and sendNotification()
		System.out.println("Private_Mehod_In_Interface.connectToDatabase()");
	}
	
	

}
