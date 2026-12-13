package Day_42_Exception_Handling;

public class InvoiceService {
	void generateInvoice() {

		// Get customers & orders details from database
		// [Connect with Database --> create db connection]
		// [get details from db ]

		try {
			connectDatabase();
			String name = null;
			name.lastIndexOf("a");// Exception occur here
			System.out.println("Generating Invoices....");
			// If exception occur closing connection code never execute that why java
			// introduced
			// finally block , it will execute whether exception came or not
			// Closing Connection
			//closingConnection();
		} catch (Exception e) {
			System.out.println("Some exception");
			e.printStackTrace();
          //Mandatory executable block
		 //We write closing Logic inside finally it might be dbclosing , or file closing or other closing logic 
		 System.exit(0);//kill JVM
		 //this method is s a built-in static method in Java that immediately stops 
         //	the currently running program and shuts down the Java Virtual Machine (JVM)
		 //including finally block
		
		}finally {
			System.out.println("I am inside finally block");
			closingConnection();
			
		}

	}

	private void connectDatabase() { // Connection Object

		System.out.println("Connecting with database...");

	}

	private void closingConnection() {

		System.out.println("Connection is closing soon...");

	}
}
