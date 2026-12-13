package Day_39_Our_Marker;

public class Driver {
	
	
	public static void main(String args[]) {
		
		User user = new User("Rohit","rj123");
		
		DataCleaner dc = new DataCleaner();
		
		dc.clean(user);
		
	}

}
