package Day_42_Exception_Handling;

public class Driver {

	public static void main(String[] args) {

		Account account = new Account();
		String accNo = null;
		account.doActivate(accNo);

	}

}

class Account {

	void doActivate(String accNo) {
		System.out.println("Account.doActivate()...Start");
		validateAccDetails(accNo);
		System.out.println("Account.doActivate()...End");

	}

	private boolean validateAccDetails(String accNo) {
		System.out.println("Account.validateAccDetails()...Start");
		boolean isValid = accNo.startsWith("SBI");
		System.out.println("Account.validateAccDetails()...End");
		return isValid;

	}

}
