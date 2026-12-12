package Day_6;

public class BankAccount {
	
	double balance;
	static int interestRate = 5;
	
	public BankAccount(double balance) {
		this.balance=balance;
	}
	
	public static void main(String args[]) {
		BankAccount account1 = new BankAccount(8000);
		System.out.println(account1.balance);
		System.out.println(BankAccount.interestRate);
		
		BankAccount account2 = new BankAccount(9000);
		System.out.println(account2.balance);
		System.out.println(BankAccount.interestRate);
		
		
	}
	

}
