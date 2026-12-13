package Day_39_Our_Marker;

public class DataCleaner {
	
	public void  clean(Object obj) {
		if(obj instanceof Cleanable) {
			System.out.println("Allowed to perform the Data cleaning");
		}
		else {
			System.err.println("Not Allowed");
						
		}

	}
	

}
