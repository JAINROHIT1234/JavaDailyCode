package Day_44_Type_Of_Exception;

import ExceptionPractice.FundTransferException;

public class PaymentMgmt {

	public void openAccount(String name, String address) {

		try {
			doPayment("Btm Stage1", 2000);
		} catch (FundTransferException e) {
			e.printStackTrace();
		}

	}

	public void doPayment(String account, int amount) throws FundTransferException {
		try {
			checkBalance(account, amount);
		} catch (InsufficientBalanceException e) {
			throw new FundTransferException(
					"You do not have enough balance OR " + "in case you have opened the account recently "
							+ "please waits for 24hrs before doing fund transfer");
		}

	}

	private boolean checkBalance(String account, int amount) throws InsufficientBalanceException {
		boolean checkBalanceStatus = false;
		int balance = 1000;
		if (amount > balance) {
			throw new InsufficientBalanceException(
					account + "does not have enough balance and current balance is " + balance);
		} else {

			checkBalanceStatus = true;
			System.out.println(amount + " Deducted Successfully From " + account);

		}

		return checkBalanceStatus;
	}

}
