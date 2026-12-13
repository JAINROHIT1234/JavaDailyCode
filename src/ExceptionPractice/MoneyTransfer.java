package ExceptionPractice;

public class MoneyTransfer {
	double balance = 1000;

	void doPayment(String name, double amount) throws FundTransferException {
		try {
			checkBalance(amount);
			System.out.println("Money Transfered ..." + amount);
		} catch (InsufficientBalanceException suf) {
			throw new FundTransferException(
					"Wait for 24 hours from Opening time" + " or Update your Balance , your Balance is Low");
		}

	}

	private boolean checkBalance(double amount) throws InsufficientBalanceException {
		boolean possible = false;
		if (amount > balance) {
			throw new InsufficientBalanceException("Insufficient Balance");
		} else {
			possible = true;
		}
		return possible;

	}

}
