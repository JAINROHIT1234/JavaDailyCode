package Day_35_Default_Method_In_Interface;

public class MainMultiFunction {

	public static void main(String args[]) {
		
		IScannable scan = new MultiFunctionMachine();
		scan.printDocument();
		scan.scanDocument();
		scan.showStatus();
//		System.out.println(IPrintable.super.showStatus());
		
		
		
	}
	
}
