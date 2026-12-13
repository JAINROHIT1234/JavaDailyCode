
package PracticingCloning;

public class BankAccount implements Cloneable {
	
	int accountNumber;
	String holderName;
	double balance;
	Nominee nominee;

	public BankAccount(int accountNumber, String holderName, double balance, Nominee nominee) {
		super();
		this.accountNumber = accountNumber;
		this.holderName = holderName;
		this.balance = balance;
		this.nominee = nominee;
	}
	
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
		
}
