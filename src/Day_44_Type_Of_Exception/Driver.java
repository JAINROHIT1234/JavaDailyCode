package Day_44_Type_Of_Exception;

public class Driver {

	void openAccount(String accNo, String address) {

		System.out.println("Driver.openAccount()...Start");
		activateAccount(accNo);
        System.out.println("Driver.openAccount()...End");
	}

	private void activateAccount(String accNo) {

		System.out.println("Driver.activateAccount() Start");

		try {

			checkAccountStatus("IDBI_040170...");

		} catch (Exception e) {

			e.printStackTrace();

		}
		System.out.println("Driver.activateAccount() end ");

	}

	private boolean checkAccountStatus(String accNo) throws Exception {
        boolean status=false;
		try {
			accNo.startsWith("SBI");// NPI --> Risky code
			return true;
		} catch (NullPointerException e) {
			// throw --> create new Exception object and throw it to the caller

			throw new Exception("Account number is not starting with SBI");

		}


	}
	
	public static void main(String args[]) {
		
		Driver d = new Driver();
		d.openAccount("IDBI_040170...","Parkota_Sagar");
		
	}

}
