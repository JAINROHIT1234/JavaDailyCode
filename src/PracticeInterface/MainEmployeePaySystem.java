package PracticeInterface;

public interface MainEmployeePaySystem {
	
	public static void main(String args[]) {
		PaymentSystem ps = new UPIPayment();
		PaymentSystem.paymentRules();
		ps.processPayment(2000);
		ps.printReceipt();
		
		ps = new CardPayment();
		PaymentSystem.paymentRules();
		ps.processPayment(-1000);
		ps.printReceipt();
		
		
		
	}
	
	

}
