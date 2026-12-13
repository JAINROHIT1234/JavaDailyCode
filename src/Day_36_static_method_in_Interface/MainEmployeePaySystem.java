package Day_36_static_method_in_Interface;

public class MainEmployeePaySystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IPaymentService payserve = new CardPayment();
		payserve.processPayment(3000);
		payserve.printReceipt();
		IPaymentService.paymentRules();
		
		payserve = new UPIPayment();
		IPaymentService.paymentRules();
		payserve.processPayment(-1000);
		payserve.printReceipt();
		

	}

}
