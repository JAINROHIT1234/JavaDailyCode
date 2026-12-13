package Day_42_Exception_Handling;

public class Handling {

	public static void main(String args[]) {

		Handling exc = new Handling();
		String accNo = null;
		String address[] = { "Stage 1st "," Banglore India" };
		exc.doAccActivate(accNo, address);

	}

	void doAccActivate(String accNo, String address[]) {

		System.out.println("Handling.doAccActivate()....Starting");
		validateAccDetails(accNo, address);
		System.out.println("Handling.doAccActivate()....Ending");

	}

	public boolean validateAccDetails(String accNo, String address[]) {

		System.out.println("Handling.validateAccDetails()..");

		System.out.println("Validating account Details..");

		System.out.println("Checking account status..");

		int accountType = 1;

		String bankName = "State Bank of India";

		boolean isActive = true;

		System.out.println("Account Type : " + accountType);
		System.out.println("BAnk Name :" + bankName);
		System.out.println("Account Active :" + isActive);
		boolean isValid = false;
		try {
			String homeAddress = address[0];
			System.out.println("Home Address : " + homeAddress);
			isValid = accNo.startsWith("SBI");
			int amount = 100 / 0;
			int checkAcc = Integer.parseInt(accNo);

		} catch (NullPointerException e) {

			System.out.println("Account Should not be Null ! ");
			e.printStackTrace();

		} catch (IndexOutOfBoundsException i) {

			System.out.println("Index reach out of Bound ");
			i.printStackTrace();

		} catch (ArithmeticException e) {

			System.out.println("Divisor cannot be Zero");
			e.printStackTrace();

		}

		System.out.println("Account Validation Completed ...");
		System.out.println("Handling.validateAccDetails()");
		
		return isValid;

	}

}