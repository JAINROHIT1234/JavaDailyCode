package Day_43_finally_Block;

public class AccountMngmt {

	void openAccount(String name, String address) {

		System.out.println("AccountMngmt.openAccount() ...Start");
		validateAcc("1452897639");
		System.out.println("AccountMngmt.openAccount()...End");

	}

	private void validateAcc(String accNO) {

		System.out.println("AccountMngmt.validateAcc()...Start");
		try {
			checkAccountStatus(null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("AccountMngmt.validateAcc().. End");
	}
	
  //throws --> somebody calling this method , be ready for handle this Exception
	
	private boolean checkAccountStatus(String accNo) throws Exception {

		System.out.println("AccountMngmt.checkAccountStatus()...Start");

		try {
			accNo.startsWith("SBI");// NPE //Handle it or throw it
		} catch (Exception e) {
			//throw create new Exception object and throw it to the callerr of that method 
			throw new Exception("AccountNo is not Started With SBI");
		}

		System.out.println("AccountMngmt.checkAccountStatus()...End");
		return false;
	}

}
