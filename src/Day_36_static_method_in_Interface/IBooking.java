package Day_36_static_method_in_Interface;

public interface IBooking {
	
	void book();
	void cancelBooking();
	void checkStatus();
     
	
    //	version Java 8 introduce static 
	
	// static method is used for Repeating same task in every class so we write once in 
	//interface and use that matter without writing there same functionality again and again 
	
	public static void printTicket(String path, String contents) {
		
		System.out.println("IBooking.printTicket()");
		
	}
	
}
