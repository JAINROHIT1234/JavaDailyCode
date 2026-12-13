package Day_34_Interface;

public class MainBankAcc {

	public static void main(String args[]) {

		IBankAccount b = new SavingAccount();
		b.currentAccount(100);
		b.savingAccount(10000);

	}
	
	
}
