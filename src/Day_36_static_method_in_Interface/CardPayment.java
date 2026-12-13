package Day_36_static_method_in_Interface;

public class CardPayment implements IPaymentService{
    double balance = 80000;
	@Override
	public void processPayment(double amount) {
		
		validateAmount(amount);
		
		balance = balance - amount;
		
		System.out.println("Payment of Ruppess  " + amount + " by CreditCard");
		
	}

}
