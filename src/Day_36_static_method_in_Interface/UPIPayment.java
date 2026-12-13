package Day_36_static_method_in_Interface;

public class UPIPayment implements IPaymentService{
    
	double balance = 90000;
	@Override
	public void processPayment(double amount) {
		
		validateAmount(amount);
		
		balance = balance - amount;
		
		System.out.println("Payment of rupees  " + amount  + "Phone/Paytm");
		
	}
	

}
