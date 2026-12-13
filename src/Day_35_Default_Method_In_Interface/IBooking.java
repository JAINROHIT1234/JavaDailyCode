package Day_35_Default_Method_In_Interface;

/**
 * From 2010
 */

public interface IBooking {
	
	void  book();
	void cancelBooking();
	void  checkStatus();	
	
	// Optional -- 2020
	//If we want in  some classes so we can use this method as a Optional method Uses in some classes
	
	public default void autoUpgrade() {
		
		
		
	}
	
	
  
	
	

}
