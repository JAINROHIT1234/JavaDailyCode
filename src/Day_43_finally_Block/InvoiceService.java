package Day_43_finally_Block;

public class InvoiceService {

	void generateInvoice() {
		try {
			connectingDatabase(); // Creating Connection
			String name = null;
			name.charAt(2);
			// If Exception found from here code will do not execute so if we want to
			// execute some code
			// or closeConnection so we can put that code inside finally block
			closeDatabase(); // Closing Connection

		} catch (NullPointerException e) {

			System.out.println("Name Should be some String : ");

		} finally {
			// Mandatory Executable Block (either there is Exception or Not Exception )
			closeDatabase();

		}

	}

	void connectingDatabase() {

		System.out.println("InvoiceService.connectingDatabase()");

	}

	void closeDatabase() {

		System.out.println("InvoiceService.closeDatabase()");

	}

}
