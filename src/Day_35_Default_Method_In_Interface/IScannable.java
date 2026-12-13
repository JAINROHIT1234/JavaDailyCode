package Day_35_Default_Method_In_Interface;

public interface IScannable extends IPrintable{
	
	void scanDocument();
	
	default void showStatus() {
		
		System.out.println("Scanner is Ready");
		
	}
	
	

}
