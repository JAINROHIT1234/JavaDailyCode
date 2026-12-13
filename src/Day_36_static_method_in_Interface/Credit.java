package Day_36_static_method_in_Interface;

public class Credit implements ITransaction{
	
	void welcomeAtmMsg() {
		ITransaction.welcomeMsg();	
	};
	
	
	public double creditTrans(int amount) {
		double balance=2000;
		balance = balance + amount;
	    ITransaction.thankUmsg();
		return balance;
	
	}
	
	
	public double debitTrans(int amount) {
		double balance= 6000;
		balance = balance - amount;
		return balance;	
	}
	

}
