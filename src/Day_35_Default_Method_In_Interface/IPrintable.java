package Day_35_Default_Method_In_Interface;

public interface IPrintable {
	
	void printDocument();
	
	default void showStatus() {

		System.out.println("Printer is Ready");
		
	}

}
